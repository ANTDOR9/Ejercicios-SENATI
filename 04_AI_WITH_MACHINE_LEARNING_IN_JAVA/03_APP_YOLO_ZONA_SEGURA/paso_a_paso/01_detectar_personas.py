# PASO 1: detectar personas en una foto con YOLO
# Uso:  python 01_detectar_personas.py foto.jpg
import sys
import cv2
from ultralytics import YOLO

ruta = sys.argv[1] if len(sys.argv) > 1 else "foto.jpg"

modelo = YOLO("yolo26n.pt")          # si no existe, se descarga solo
imagen = cv2.imread(ruta)
if imagen is None:
    sys.exit(f"No se pudo abrir la imagen: {ruta}")

# classes=[0] -> solo personas (en el dataset COCO la clase 0 es "person")
resultado = modelo.predict(imagen, classes=[0], conf=0.40, verbose=False)[0]

for i, caja in enumerate(resultado.boxes, start=1):
    x1, y1, x2, y2 = map(int, caja.xyxy[0])      # esquinas de la caja
    confianza = float(caja.conf[0])               # que tan seguro esta (0 a 1)
    print(f"Persona {i}: caja=({x1},{y1})-({x2},{y2})  confianza={confianza:.2f}")
    cv2.rectangle(imagen, (x1, y1), (x2, y2), (0, 200, 0), 2)
    cv2.putText(imagen, f"Persona {confianza:.2f}", (x1, y1 - 8),
                cv2.FONT_HERSHEY_SIMPLEX, 0.6, (0, 200, 0), 2)

print("Total de personas:", len(resultado.boxes))
cv2.imwrite("resultado_paso1.jpg", imagen)
print("Imagen guardada: resultado_paso1.jpg")
