# Crea el entorno virtual de la app Zona Segura e instala las librerias.
# Basado en el instalador del profesor (configuracion_entorno_py_cv), con estos cambios:
#   - El entorno .venv se crea en la carpeta de la app (03_APP_YOLO_ZONA_SEGURA), no en VISION_ARTIFICIAL.
#   - Se agrega Flask (lo necesita la pagina web de la app).
#   - Las versiones se guardan en versiones_instaladas.txt (no se pisa requirements.txt).
#   - Corregidos los mensajes "\\n" y la doble barra en el comando activate.
import subprocess
import sys
from pathlib import Path

carpeta_app = Path(__file__).resolve().parent.parent      # 03_APP_YOLO_ZONA_SEGURA
entorno = carpeta_app / ".venv"
python_entorno = entorno / "Scripts" / "python.exe"
# mediapipe 0.10.21: version que usa la clase (trae la API clasica mp.solutions: manos, rostro, pose)
LIBRERIAS = ["opencv-python", "ultralytics", "mediapipe==0.10.21", "lap", "flask"]

print("\nCarpeta de la app:", carpeta_app)

if not entorno.exists():
    print("\nCreando entorno virtual .venv ...")
    subprocess.run([sys.executable, "-m", "venv", str(entorno)], check=True)
else:
    print("\nEl entorno virtual ya existe. Se reutilizara.")

print("\nActualizando pip...")
subprocess.run([str(python_entorno), "-m", "pip", "install", "--upgrade", "pip"], check=True)

print("\nInstalando:", ", ".join(LIBRERIAS))
subprocess.run([str(python_entorno), "-m", "pip", "install", *LIBRERIAS], check=True)

print("\nGuardando las versiones instaladas...")
with open(Path(__file__).resolve().parent / "versiones_instaladas.txt", "w", encoding="utf-8") as archivo:
    subprocess.run([str(python_entorno), "-m", "pip", "freeze"], stdout=archivo, check=True, text=True)

print("\nComprobando las bibliotecas...")
prueba = """
import cv2, flask, mediapipe as mp, torch, ultralytics
print("OpenCV:", cv2.__version__)
print("MediaPipe:", mp.__version__)
print("PyTorch:", torch.__version__)
print("Ultralytics:", ultralytics.__version__)
print("Flask:", flask.__version__)
print("GPU CUDA disponible:", torch.cuda.is_available())
"""
subprocess.run([str(python_entorno), "-c", prueba], check=True)

print("\nENTORNO CREADO CORRECTAMENTE")
print("Para usar la app:")
print("1. Abre una terminal en:", carpeta_app)
print(r"2. Activa el entorno:  .venv\Scripts\activate")
print("3. Entra a la app:     cd app")
print("4. Ejecuta:            python app.py")
