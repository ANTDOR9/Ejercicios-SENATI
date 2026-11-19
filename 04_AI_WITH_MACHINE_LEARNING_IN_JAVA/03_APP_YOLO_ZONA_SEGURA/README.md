# 03 · App YOLO: Zona Segura

Adaptación propia de la app de clase **"Monitoreo SST con YOLO y OpenCV"**. No es una copia: está reorganizada para entenderla por partes y tiene funciones nuevas.

> La clase usó **Python** (YOLO no tiene una versión oficial para Java). Por eso esta carpeta es Python dentro del curso de Java.

## Qué hacía la app de clase
Detectaba **personas** con YOLO en una foto, un video o la cámara, marcaba una **zona restringida** y, si alguien entraba, generaba una **alerta** con foto de evidencia y la guardaba en un CSV.

## Qué cambia en mi versión

| | App de clase | Mi versión |
|---|---|---|
| Código | Un solo `app.py` de ~400 líneas | Separado en `config.py`, `vigilante.py`, `registro.py` y `app.py` |
| Reglas | Persona en zona restringida | 1) persona en zona restringida, 2) **aforo superado**, 3) **celular detectado** |
| Aprendizaje | — | Carpeta `paso_a_paso/` con 3 scripts que construyen la idea de a poco |
| CSV | Una fila por cada detección (crece muy rápido) | Una fila **solo por alerta** (tipo, detalle y foto) |
| Video en vivo | Streaming MJPEG | Consulta de estado cada 0.4 s (más simple) |
| Interfaz | Completa, con sonido y selector de cámara | Más simple: foto, video, cámara, zona y ajustes |

## Conceptos clave

| Concepto | Qué es |
|---|---|
| **YOLO** (*You Only Look Once*) | Red neuronal que encuentra objetos en una imagen de una sola pasada. Usamos `yolo26n.pt` (la versión *nano*, rápida) |
| **COCO** | Dataset con el que se entrenó YOLO: 80 clases. La **0 es persona** y la **67 es celular** |
| **Caja** (*bounding box*) | Rectángulo `(x1, y1, x2, y2)` que encierra al objeto |
| **Confianza** | Qué tan seguro está el modelo (0 a 1). Con 0.40 se descartan las detecciones dudosas |
| **predict vs. track** | `predict` detecta en una imagen. `track` además le da un **ID** a cada persona y lo mantiene entre fotogramas |
| **Punto de los pies** | Centro de la base de la caja: `((x1 + x2) / 2, y2)`. Es donde la persona está parada |
| **Zona en porcentajes** | Las esquinas van de 0 a 1, así la misma zona sirve para cualquier tamaño de imagen |
| **pointPolygonTest** | Función de OpenCV que dice si un punto está dentro de un polígono (≥ 0 = dentro) |
| **Fotogramas de gracia** | Si alguien sale y vuelve a entrar rápido, no se repite la alerta (15 fotogramas) |

## Estructura
```
03_APP_YOLO_ZONA_SEGURA/
├── paso_a_paso/
│   ├── 01_detectar_personas.py      # YOLO en una foto: cajas y confianza
│   ├── 02_zona_restringida.py       # + zona y punto de los pies
│   └── 03_video_con_seguimiento.py  # + video/cámara con IDs (track)
├── app/
│   ├── config.py      # ajustes: modelo, aforo, zona por defecto, carpetas
│   ├── vigilante.py   # detectar, aplicar las 3 reglas y dibujar
│   ├── registro.py    # guardar alertas en CSV y fotos de evidencia
│   ├── app.py         # servidor Flask (rutas de foto, video y cámara)
│   ├── templates/index.html
│   └── static/        # app.js y style.css
├── entorno/
│   ├── instalar.bat   # doble clic: crea .venv e instala todo
│   └── configurar.py
├── requirements.txt
├── .venv/             # entorno virtual (lo crea el instalador, no se sube)
└── salida/            # se crea sola: evidencias/, videos/ y registro.csv (no se sube)
```

## Cómo ejecutar
### 1. Instalar el entorno (una sola vez)
Necesitas **Python 3.12 de 64 bits** (MediaPipe todavía no funciona en versiones más nuevas).

Haz doble clic en `entorno\instalar.bat`, o desde la terminal:
```powershell
cd 04_AI_WITH_MACHINE_LEARNING_IN_JAVA\03_APP_YOLO_ZONA_SEGURA
.\entorno\instalar.bat
```
Crea el entorno `.venv` en esta carpeta e instala OpenCV, YOLO (ultralytics), MediaPipe, LAP y Flask. Está basado en el instalador del profesor (`configuracion_entorno_py_cv`), con Flask agregado.

### 2. Usarlo cada vez
```powershell
cd 04_AI_WITH_MACHINE_LEARNING_IN_JAVA\03_APP_YOLO_ZONA_SEGURA
.\.venv\Scripts\activate
```
- Probar los pasos (con una foto o video tuyo):
  ```powershell
  cd paso_a_paso
  python 01_detectar_personas.py foto.jpg
  python 02_zona_restringida.py foto.jpg
  python 03_video_con_seguimiento.py video.mp4     # o 0 para la cámara
  ```
- Abrir la app:
  ```powershell
  cd app
  python app.py
  ```
  Se abre `http://localhost:8000`. Elige **Foto**, **Video** o **Cámara**, dibuja la zona con clics (mínimo 3 esquinas) y analiza.

> Si PowerShell no deja activar el entorno ("la ejecución de scripts está deshabilitada"), ejecuta una vez: `Set-ExecutionPolicy -Scope CurrentUser RemoteSigned`.

La primera vez, `yolo26n.pt` se descarga solo (~5 MB). Si ya tienes el de la clase, cópialo dentro de `app/` y de `paso_a_paso/`. Para que el video procesado se reproduzca en el navegador hace falta **ffmpeg**; sin él, igual puedes descargarlo.

## Ideas para seguir practicando
- Cambiar la regla del celular por otra clase de COCO (por ejemplo, 39 = botella).
- Guardar cuánto tiempo pasa cada persona dentro de la zona.
- Mostrar en la página un gráfico de personas por segundo.
