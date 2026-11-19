# PASO 3: video o camara con seguimiento (cada persona conserva su ID)
# Uso:  python 03_video_con_seguimiento.py video.mp4
#       python 03_video_con_seguimiento.py 0        (0 = camara de la PC)
# Presiona Q para salir.
import sys
import cv2
from ultralytics import YOLO

fuente = sys.argv[1] if len(sys.argv) > 1 else "0"
fuente = int(fuente) if fuente.isdigit() else fuente

modelo = YOLO("yolo26n.pt")
video = cv2.VideoCapture(fuente)
ids_vistos = set()

while True:
    ok, frame = video.read()
    if not ok:
        break
    # track (en vez de predict) asigna un ID a cada persona y lo mantiene entre fotogramas
    r = modelo.track(frame, persist=True, classes=[0], conf=0.40, verbose=False)[0]
    if r.boxes.id is not None:
        for caja, pid in zip(r.boxes.xyxy, r.boxes.id.int().tolist()):
            ids_vistos.add(pid)
            x1, y1, x2, y2 = map(int, caja)
            cv2.rectangle(frame, (x1, y1), (x2, y2), (0, 200, 0), 2)
            cv2.putText(frame, f"ID {pid}", (x1, y1 - 8), cv2.FONT_HERSHEY_SIMPLEX, 0.6, (0, 200, 0), 2)
    cv2.putText(frame, f"Personas distintas: {len(ids_vistos)}", (15, 30),
                cv2.FONT_HERSHEY_SIMPLEX, 0.8, (255, 255, 255), 2)
    cv2.imshow("Seguimiento (Q para salir)", frame)
    if cv2.waitKey(1) & 0xFF == ord("q"):
        break

video.release()
cv2.destroyAllWindows()
print("Personas distintas vistas:", len(ids_vistos))
