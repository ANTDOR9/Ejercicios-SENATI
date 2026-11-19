# Ajustes generales de la app (cambiar aqui, no dentro del codigo)
from pathlib import Path

PUERTO = 8000
MODELO = "yolo26n.pt"            # se descarga solo la primera vez

# Clases del dataset COCO que usamos
CLASE_PERSONA = 0
CLASE_CELULAR = 67

# Valores por defecto (se pueden cambiar desde la pagina)
CONFIANZA = 0.40                 # minimo de seguridad para aceptar una deteccion
AFORO_MAXIMO = 5                 # personas permitidas a la vez
ZONA_DEFECTO = [(0.50, 0.45), (0.95, 0.45), (0.95, 0.95), (0.50, 0.95)]  # en porcentajes

# Si una persona sale de la zona y vuelve antes de estos fotogramas, no se repite la alerta
FOTOGRAMAS_GRACIA = 15

# Carpetas de salida (se crean solas)
CARPETA_SALIDA = Path(__file__).resolve().parent.parent / "salida"
CARPETA_EVIDENCIAS = CARPETA_SALIDA / "evidencias"
CARPETA_VIDEOS = CARPETA_SALIDA / "videos"
ARCHIVO_CSV = CARPETA_SALIDA / "registro.csv"
