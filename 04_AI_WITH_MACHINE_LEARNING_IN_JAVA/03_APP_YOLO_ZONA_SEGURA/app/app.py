# Servidor web: recibe fotos, videos o fotogramas de la camara y devuelve el resultado
# Ejecutar:  python app.py   y abrir http://localhost:8000
import base64
import json
import shutil
import subprocess
import threading
import uuid
import webbrowser
from pathlib import Path

import cv2
import numpy as np
from flask import Flask, jsonify, render_template, request, send_from_directory

import config
import registro
from vigilante import Vigilante, obtener_modelo

app = Flask(__name__)


# ---------- Ayudas ----------
def leer_ajustes(form):
    try:
        zona = [(min(1, max(0, float(x))), min(1, max(0, float(y)))) for x, y in json.loads(form.get("zona", "[]"))]
    except (ValueError, TypeError):
        zona = []
    if len(zona) < 3:
        zona = config.ZONA_DEFECTO
    try:
        confianza = min(0.95, max(0.05, float(form.get("confianza", config.CONFIANZA))))
        aforo = max(1, int(form.get("aforo", config.AFORO_MAXIMO)))
    except ValueError:
        confianza, aforo = config.CONFIANZA, config.AFORO_MAXIMO
    return dict(zona=zona, confianza=confianza, aforo=aforo, buscar_celular=form.get("celular") == "1")


def leer_imagen(archivo):
    if archivo is None:
        return None
    return cv2.imdecode(np.frombuffer(archivo.read(), np.uint8), cv2.IMREAD_COLOR)


def a_base64(img, calidad=80):
    ok, buf = cv2.imencode(".jpg", img, [cv2.IMWRITE_JPEG_QUALITY, calidad])
    return "data:image/jpeg;base64," + base64.b64encode(buf).decode() if ok else None


# ---------- Paginas ----------
@app.get("/")
def inicio():
    return render_template("index.html", aforo=config.AFORO_MAXIMO, zona=json.dumps(config.ZONA_DEFECTO))


@app.get("/salida/<path:ruta>")
def archivos_salida(ruta):
    return send_from_directory(config.CARPETA_SALIDA, ruta)


# ---------- Foto ----------
@app.post("/api/foto")
def api_foto():
    frame = leer_imagen(request.files.get("foto"))
    if frame is None:
        return jsonify(error="El archivo no es una imagen valida."), 400
    try:
        v = Vigilante("foto", seguimiento=False, **leer_ajustes(request.form))
        img, info = v.procesar(frame, 0)
    except Exception as e:
        return jsonify(error=f"Error al analizar: {e}"), 500
    info["imagen"] = a_base64(img, 88)
    return jsonify(info)


# ---------- Camara (el navegador envia un fotograma cada ~0.3 s) ----------
camaras = {}


@app.post("/api/camara")
def api_camara():
    frame = leer_imagen(request.files.get("frame"))
    if frame is None:
        return jsonify(error="No llego el fotograma."), 400
    sesion = request.form.get("sesion", "x")[:40]
    ajustes = leer_ajustes(request.form)
    if sesion not in camaras:
        camaras.clear()                       # una sola camara a la vez
        camaras[sesion] = Vigilante("camara", **ajustes)
    v = camaras[sesion]
    v.zona, v.confianza, v.aforo, v.buscar_celular = ajustes["zona"], ajustes["confianza"], ajustes["aforo"], ajustes["buscar_celular"]
    try:
        img, info = v.procesar(frame, float(request.form.get("t", 0)))
    except Exception as e:
        return jsonify(error=f"Error al analizar: {e}"), 500
    info["imagen"] = a_base64(img, 75)
    return jsonify(info)


# ---------- Video (se procesa en segundo plano) ----------
trabajos = {}


def procesar_video(id_trabajo, ruta, ajustes):
    t = trabajos[id_trabajo]
    try:
        cap = cv2.VideoCapture(str(ruta))
        fps = cap.get(cv2.CAP_PROP_FPS) or 30
        ancho, alto = int(cap.get(cv2.CAP_PROP_FRAME_WIDTH)), int(cap.get(cv2.CAP_PROP_FRAME_HEIGHT))
        t["total"] = int(cap.get(cv2.CAP_PROP_FRAME_COUNT) or 0)
        temporal = config.CARPETA_VIDEOS / f"tmp_{id_trabajo}.mp4"
        final = config.CARPETA_VIDEOS / f"resultado_{id_trabajo}.mp4"
        salida = cv2.VideoWriter(str(temporal), cv2.VideoWriter_fourcc(*"mp4v"), fps, (ancho, alto))
        v = Vigilante("video", **ajustes)
        while not t["cancelar"]:
            ok, frame = cap.read()
            if not ok:
                break
            img, info = v.procesar(frame, v.fotograma / fps)
            salida.write(img)
            vista = img if ancho <= 900 else cv2.resize(img, (900, int(alto * 900 / ancho)))
            t.update(info, imagen=a_base64(vista, 65))
        cap.release()
        salida.release()
        # El navegador no reproduce "mp4v": si hay ffmpeg, se convierte a H.264
        if shutil.which("ffmpeg"):
            subprocess.run(["ffmpeg", "-y", "-loglevel", "error", "-i", str(temporal),
                            "-vcodec", "libx264", "-pix_fmt", "yuv420p", str(final)])
        if final.exists():
            temporal.unlink(missing_ok=True)
        else:
            temporal.replace(final)
        t["video"] = f"/salida/videos/{final.name}"
    except Exception as e:
        t["error"] = str(e)
    finally:
        t["listo"] = True
        Path(ruta).unlink(missing_ok=True)


@app.post("/api/video")
def api_video():
    archivo = request.files.get("video")
    if archivo is None or not archivo.filename:
        return jsonify(error="No llego ningun video."), 400
    id_trabajo = uuid.uuid4().hex[:8]
    ruta = config.CARPETA_VIDEOS / f"entrada_{id_trabajo}{Path(archivo.filename).suffix or '.mp4'}"
    archivo.save(ruta)
    trabajos[id_trabajo] = dict(total=0, fotograma=0, listo=False, cancelar=False, error=None, video=None, imagen=None)
    threading.Thread(target=procesar_video, args=(id_trabajo, ruta, leer_ajustes(request.form)), daemon=True).start()
    return jsonify(id=id_trabajo)


@app.get("/api/video/<id_trabajo>")
def api_video_estado(id_trabajo):
    t = trabajos.get(id_trabajo)
    if t is None:
        return jsonify(error="Trabajo no encontrado."), 404
    progreso = 100 if t["listo"] else (round(100 * t["fotograma"] / t["total"]) if t["total"] else 0)
    return jsonify({**t, "progreso": progreso})


@app.post("/api/video/<id_trabajo>/cancelar")
def api_video_cancelar(id_trabajo):
    if id_trabajo in trabajos:
        trabajos[id_trabajo]["cancelar"] = True
    return jsonify(ok=True)


# ---------- Alertas ----------
@app.get("/api/alertas")
def api_alertas():
    filas, total = registro.ultimas_alertas(10)
    return jsonify(total=total, alertas=filas)


if __name__ == "__main__":
    print("Cargando modelo YOLO...")
    obtener_modelo()
    url = f"http://localhost:{config.PUERTO}"
    print(f"Listo. Abre {url}  (Ctrl + C para detener)")
    threading.Timer(1.5, lambda: webbrowser.open(url)).start()
    app.run(host="127.0.0.1", port=config.PUERTO, threaded=True)
