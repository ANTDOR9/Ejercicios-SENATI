# S09 · KNN 2D y normalización

**Material:** Clase de KNN · KNN 2D Y NORMALIZACIÓN (docx)

## La idea
KNN clasifica un punto nuevo mirando a sus **k vecinos más cercanos**: 1) calcular distancias, 2) ordenar, 3) votar. La **normalización min-max** `(x − min) / (max − min)` deja todas las columnas entre 0 y 1 para que ninguna domine la distancia.

## Archivos
- `KNN.java`: los 4 ejercicios del documento (incluye el 1D con y sin normalizar) y el ejercicio de los alumnos de clase

## Cómo ejecutar
Abre una terminal en esta carpeta:
```bash
javac KNN.java
java KNN
```

**Ojo con los empates de distancia:** en el ejercicio 1, B y C están a la misma distancia (1.41) de P. Con k = 3 no importa, porque ambos votan.

## Salida
```
=== Ejercicio 1 (2D)  (P = [3.0, 2.0], k = 3) ===
  1. B [2.0, 1.0]     d = 1.41  Rojo  <- vota
  2. C [4.0, 3.0]     d = 1.41  Azul  <- vota
  3. A [1.0, 1.0]     d = 2.24  Rojo  <- vota
  4. D [5.0, 4.0]     d = 2.83  Azul
  Votos: {Rojo=2, Azul=1}  ->  P es Rojo

=== Ejercicio 2 (2D)  (P = [3.0, 3.0], k = 3) ===
  1. C [4.0, 3.0]     d = 1.00  Perro  <- vota
  2. B [2.0, 2.0]     d = 1.41  Gato  <- vota
  3. A [1.0, 2.0]     d = 2.24  Gato  <- vota
  4. D [6.0, 5.0]     d = 3.61  Perro
  Votos: {Gato=2, Perro=1}  ->  P es Gato

=== Ejercicio 3 (1D, datos originales)  (P = [25.0], k = 3) ===
  1. B [20.0]         d = 5.00  Rojo  <- vota
  2. C [30.0]         d = 5.00  Azul  <- vota
  3. A [10.0]         d = 15.00  Rojo  <- vota
  4. D [50.0]         d = 25.00  Azul
  Votos: {Rojo=2, Azul=1}  ->  P es Rojo

=== Ejercicio 3 (1D, normalizado min-max)  (P = [0.375], k = 3) ===
  1. B [0.25]         d = 0.13  Rojo  <- vota
  2. C [0.5]          d = 0.13  Azul  <- vota
  3. A [0.0]          d = 0.38  Rojo  <- vota
  4. D [1.0]          d = 0.63  Azul
  Votos: {Rojo=2, Azul=1}  ->  P es Rojo

=== Ejercicio 4 (1D)  (P = [25.0], k = 3) ===
  1. C [30.0]         d = 5.00  Azul  <- vota
  2. B [10.0]         d = 15.00  Rojo  <- vota
  3. D [40.0]         d = 15.00  Azul  <- vota
  4. A [0.0]          d = 25.00  Rojo
  Votos: {Rojo=1, Azul=2}  ->  P es Azul

=== Clase: alumnos (X)  (P = [3.0, 3.0], k = 3) ===
  1. B [2.0, 2.0]     d = 1.41  0  <- vota
  2. D [4.0, 4.0]     d = 1.41  1  <- vota
  3. C [3.0, 1.0]     d = 2.00  0  <- vota
  4. E [5.0, 4.0]     d = 2.24  1
  5. F [4.0, 5.0]     d = 2.24  1
  6. A [1.0, 1.0]     d = 2.83  0
  Votos: {0=2, 1=1}  ->  P es 0
```

## Practica tú
- En el ejercicio 4, ¿qué pasa si usas k = 1?

  <details><summary>Ver respuesta</summary>

  El más cercano es C (Azul, d = 5), así que P sería **Azul** igual.

  </details>
