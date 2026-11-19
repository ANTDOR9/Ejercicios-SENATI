# Guarda las alertas en un CSV y las fotos de evidencia en una carpeta
import csv
import threading
from datetime import datetime

import cv2

import config

COLUMNAS = ["fecha_hora", "origen", "fotograma", "tiempo_s", "tipo_alerta", "detalle", "evidencia"]
_candado = threading.Lock()

config.CARPETA_EVIDENCIAS.mkdir(parents=True, exist_ok=True)
config.CARPETA_VIDEOS.mkdir(parents=True, exist_ok=True)


def guardar_alertas(origen, fotograma, tiempo, alertas, imagen):
    """alertas: lista de (tipo, detalle). Guarda UNA foto de evidencia y una fila por alerta."""
    if not alertas:
        return None
    marca = datetime.now().strftime("%Y%m%d_%H%M%S")
    nombre = f"{origen}_{marca}_f{fotograma:05d}.jpg"
    cv2.imwrite(str(config.CARPETA_EVIDENCIAS / nombre), imagen)

    with _candado:
        nuevo = not config.ARCHIVO_CSV.exists()
        with open(config.ARCHIVO_CSV, "a", newline="", encoding="utf-8-sig") as f:
            escritor = csv.writer(f)
            if nuevo:
                escritor.writerow(COLUMNAS)
            ahora = datetime.now().isoformat(sep=" ", timespec="seconds")
            for tipo, detalle in alertas:
                escritor.writerow([ahora, origen, fotograma, round(tiempo, 2), tipo, detalle, nombre])
    return nombre


def ultimas_alertas(cantidad=10):
    if not config.ARCHIVO_CSV.exists():
        return [], 0
    with _candado, open(config.ARCHIVO_CSV, newline="", encoding="utf-8-sig") as f:
        filas = list(csv.DictReader(f))
    return filas[-cantidad:][::-1], len(filas)
