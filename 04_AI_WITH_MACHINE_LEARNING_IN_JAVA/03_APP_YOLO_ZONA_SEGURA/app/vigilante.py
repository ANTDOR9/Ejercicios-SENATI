# Logica principal: detectar con YOLO, aplicar las 3 reglas y dibujar el resultado
#   Regla 1: persona dentro de la zona restringida
#   Regla 2: aforo superado (mas personas de las permitidas)
#   Regla 3: celular detectado (opcional)
import threading

import cv2
import numpy as np
from ultralytics import YOLO

import config
import registro

_modelo = None
_candado_modelo = threading.Lock()

VERDE, ROJO, NARANJA, BLANCO, NEGRO = (0, 190, 0), (0, 0, 230), (0, 140, 255), (255, 255, 255), (0, 0, 0)
FUENTE = cv2.FONT_HERSHEY_SIMPLEX


def obtener_modelo():
    global _modelo
    if _modelo is None:
        _modelo = YOLO(config.MODELO)
    return _modelo


def texto(img, msg, pos, escala, color=BLANCO):
    cv2.putText(img, msg, pos, FUENTE, escala, NEGRO, 4, cv2.LINE_AA)   # borde negro para que se lea
    cv2.putText(img, msg, pos, FUENTE, escala, color, 2, cv2.LINE_AA)


class Vigilante:
    def __init__(self, origen, zona, confianza, aforo, buscar_celular, seguimiento=True):
        self.origen = origen              # "foto", "video" o "camara"
        self.zona = zona                  # lista de puntos en porcentajes
        self.confianza = confianza
        self.aforo = aforo
        self.buscar_celular = buscar_celular
        self.seguimiento = seguimiento    # track (con IDs) o predict (sin IDs)
        self.fotograma = 0
        self.ids_vistos = set()
        self.ultimo_en_zona = {}          # id -> ultimo fotograma en que estuvo en la zona
        self.aforo_superado = False
        self.ultimo_celular = -999
        self.total_alertas = 0

    def _detectar(self, frame):
        clases = [config.CLASE_PERSONA] + ([config.CLASE_CELULAR] if self.buscar_celular else [])
        modelo = obtener_modelo()
        with _candado_modelo:
            if self.seguimiento:
                if self.fotograma == 1:
                    modelo.predictor = None          # reinicia los IDs al empezar otra fuente
                return modelo.track(frame, persist=True, classes=clases, conf=self.confianza, verbose=False)[0]
            modelo.predictor = None
            return modelo.predict(frame, classes=clases, conf=self.confianza, verbose=False)[0]

    def procesar(self, frame, tiempo):
        self.fotograma += 1
        alto, ancho = frame.shape[:2]
        k = max(0.7, ancho / 900)                    # escala de letras y lineas
        poligono = np.array([(int(x * ancho), int(y * alto)) for x, y in self.zona], np.int32)
        r = self._detectar(frame)

        personas, celulares = [], []
        if r.boxes is not None and len(r.boxes):
            if r.boxes.id is not None:
                ids = r.boxes.id.int().tolist()                 # IDs del seguimiento
            elif not self.seguimiento:
                ids = list(range(1, len(r.boxes) + 1))          # foto: se numeran 1, 2, 3...
            else:
                ids = [None] * len(r.boxes)                     # el seguimiento aun no asigna ID
            for caja, clase, conf, pid in zip(r.boxes.xyxy.tolist(), r.boxes.cls.int().tolist(), r.boxes.conf.tolist(), ids):
                x1, y1, x2, y2 = map(int, caja)
                if clase == config.CLASE_CELULAR:
                    celulares.append((x1, y1, x2, y2, conf))
                    continue
                pies = ((x1 + x2) / 2, y2)
                dentro = cv2.pointPolygonTest(poligono, pies, False) >= 0
                personas.append(dict(id=pid, caja=(x1, y1, x2, y2), conf=conf, pies=pies, dentro=dentro))
                if pid is not None:
                    self.ids_vistos.add(pid)

        # ---------- Reglas ----------
        alertas = []
        for p in personas:                                       # Regla 1
            if not p["dentro"]:
                continue
            clave = p["id"] if p["id"] is not None else "sin_id"
            ultimo = self.ultimo_en_zona.get(clave)
            if ultimo is None or self.fotograma - ultimo > config.FOTOGRAMAS_GRACIA:
                alertas.append(("ZONA_RESTRINGIDA", f"persona {p['id'] if p['id'] is not None else '?'}"))
            self.ultimo_en_zona[clave] = self.fotograma

        supera = len(personas) > self.aforo                      # Regla 2: solo al pasar el limite
        if supera and not self.aforo_superado:
            alertas.append(("AFORO", f"{len(personas)} personas (maximo {self.aforo})"))
        self.aforo_superado = supera

        if celulares:                                            # Regla 3
            if self.fotograma - self.ultimo_celular > config.FOTOGRAMAS_GRACIA:
                alertas.append(("CELULAR", f"{len(celulares)} celular(es)"))
            self.ultimo_celular = self.fotograma

        # ---------- Dibujo ----------
        img = frame.copy()
        capa = img.copy()
        cv2.fillPoly(capa, [poligono], ROJO)
        img = cv2.addWeighted(capa, 0.30, img, 0.70, 0)
        cv2.polylines(img, [poligono], True, ROJO, max(2, int(2 * k)))

        for p in personas:
            x1, y1, x2, y2 = p["caja"]
            color = ROJO if p["dentro"] else VERDE
            etiqueta = (f"ID {p['id']} " if p["id"] is not None else "") + f"{p['conf']:.2f}"
            cv2.rectangle(img, (x1, y1), (x2, y2), color, max(2, int(2 * k)))
            texto(img, etiqueta, (x1, max(18, y1 - 6)), 0.5 * k, color)
            cv2.circle(img, (int(p["pies"][0]), int(p["pies"][1])), max(3, int(4 * k)), color, -1)
        for x1, y1, x2, y2, conf in celulares:
            cv2.rectangle(img, (x1, y1), (x2, y2), NARANJA, max(2, int(2 * k)))
            texto(img, f"celular {conf:.2f}", (x1, max(18, y1 - 6)), 0.5 * k, NARANJA)

        en_zona = sum(p["dentro"] for p in personas)
        color_aforo = ROJO if supera else BLANCO
        texto(img, f"Personas: {len(personas)}/{self.aforo}  |  En zona: {en_zona}", (12, int(30 * k)), 0.75 * k, color_aforo)

        evidencia = registro.guardar_alertas(self.origen, self.fotograma, tiempo, alertas, img)
        self.total_alertas += len(alertas)

        info = dict(
            fotograma=self.fotograma, tiempo=round(tiempo, 1),
            personas=len(personas), en_zona=en_zona, celulares=len(celulares),
            aforo=self.aforo, aforo_superado=supera, distintas=len(self.ids_vistos),
            alertas=self.total_alertas, nuevas=[a[0] for a in alertas],
            evidencia=f"/salida/evidencias/{evidencia}" if evidencia else None,
        )
        return img, info
