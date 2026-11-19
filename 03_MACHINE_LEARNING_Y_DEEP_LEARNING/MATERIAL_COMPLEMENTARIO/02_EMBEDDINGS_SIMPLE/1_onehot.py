#EJERCICIO 1: ¿Por qué "one-hot" es una mala forma de representar palabras?
import numpy as np

palabras = ["rey", "reina", "manzana"]

#One-hot = un vector con un solo 1, el resto ceros
rey     = np.array([1, 0, 0])
reina   = np.array([0, 1, 0])
manzana = np.array([0, 0, 1])

#Similitud coseno: mide qué tan "parecidos" son dos vectores (1=iguales, 0=nada que ver)
def similitud(a, b):
    return np.dot(a, b) / (np.linalg.norm(a) * np.linalg.norm(b))

print("rey vs reina:  ", similitud(rey, reina))
print("rey vs manzana:", similitud(rey, manzana))

#Ambas dan 0.0 -> para one-hot, "rey" y "reina" son TAN distintas
#como "rey" y "manzana". No existe noción de significado, solo de identidad.
