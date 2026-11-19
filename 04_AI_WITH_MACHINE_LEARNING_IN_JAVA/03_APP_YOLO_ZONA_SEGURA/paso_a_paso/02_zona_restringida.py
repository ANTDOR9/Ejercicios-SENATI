# PASO 2: saber si cada persona pisa una zona restringida
# Uso:  python 02_zona_restringida.py foto.jpg
import sys
import cv2
import numpy as np
from ultralytics import YOLO

ruta = sys.argv[1] if len(sys.argv) > 1 else "foto.jpg"
modelo = YOLO("yolo26n.pt")
imagen = cv2.imread(ruta)
if imagen is None:
    sys.exit(f"No se pudo abrir la imagen: {ruta}")
alto, ancho = imagen.shape[:2]

# La zona se define con porcentajes (0 a 1) para que sirva en cualquier tamano de imagen.
# Aqui: la mitad derecha de abajo.
ZONA = [(0.50, 0.45), (0.95, 0.45), (0.95, 0.95), (0.50, 0.95)]
poligono = np.array([(int(x * ancho), int(y * alto)) for x, y in ZONA], np.int32)

resultado = modelo.predict(imagen, classes=[0], conf=0.40, verbose=False)[0]

# Dibujar la zona en rojo semitransparente
capa = imagen.copy()
cv2.fillPoly(capa, [poligono], (0, 0, 255))
imagen = cv2.addWeighted(capa, 0.25, imagen, 0.75, 0)

en_zona = 0
for caja in resultado.boxes:
    x1, y1, x2, y2 = map(int, caja.xyxy[0])
    # Usamos los PIES (centro de la base de la caja): es donde la persona esta parada
    pies = ((x1 + x2) / 2, y2)
    # pointPolygonTest: >= 0 significa dentro o en el borde del poligono
    dentro = cv2.pointPolygonTest(poligono, pies, False) >= 0
    color = (0, 0, 255) if dentro else (0, 200, 0)
    en_zona += dentro
    cv2.rectangle(imagen, (x1, y1), (x2, y2), color, 2)
    cv2.circle(imagen, (int(pies[0]), int(pies[1])), 5, color, -1)

print(f"Personas: {len(resultado.boxes)}  |  En zona restringida: {en_zona}")
cv2.imwrite("resultado_paso2.jpg", imagen)
print("Imagen guardada: resultado_paso2.jpg")
