#EJERCICIO 2: ¿Qué es exactamente una capa Embedding? -> Una tabla.
from tensorflow.keras import layers
import numpy as np

vocabulario = ["rey", "reina", "perro"]   #3 palabras
dim = 4                                    #cada palabra sera un vector de 4 numeros

#Creamos la capa y forzamos a que arme sus pesos (la tabla)
capa = layers.Embedding(input_dim=len(vocabulario), output_dim=dim)
capa.build((None,))

tabla = capa.get_weights()[0]   # esto ES toda la capa: una matriz 3x4
print("Forma de la tabla:", tabla.shape, "-> 3 palabras x 4 numeros cada una\n")

for i, palabra in enumerate(vocabulario):
    print(f"{palabra:8s} -> fila {i} de la tabla -> {tabla[i]}")

#"Buscar el embedding de una palabra" = tomar su fila de la tabla. Nada mas.
#Esa tabla se ajusta con backprop igual que cualquier otro peso de la red.
