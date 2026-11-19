# S07 · Entropía y ganancia de información

**Material:** Sesión 7 · Oracle 4-2 y 4-3 · EJERCICIO PROPUESTO ENTROPÍA (docx)

## La idea
`H(S) = -suma(p · log2 p)` mide qué tan mezcladas están las clases (0 = todas iguales, 1 = mitad y mitad). La **ganancia** de un atributo es cuánto baja esa entropía al dividir por él. El atributo con mayor ganancia va primero en el árbol.

## Archivos
- `Entropia.java`: calcula todo el ejemplo de la sesión 7 y el ejercicio propuesto

## Cómo ejecutar
Abre una terminal en esta carpeta:
```bash
javac Entropia.java
java Entropia
```

Los resultados coinciden con la diapositiva (0.954, 0.905, 0.405, ganancias 0.0488 y 0.5488) y con las respuestas del ejercicio propuesto. **El mejor atributo es Humedad / Preparación.**

## Salida
```
=== Ejemplo de la sesion 7 ===
H(S) = 0.9544
  H(Temperatura = Alta) = 1.0000  (4 filas)
  H(Temperatura = Baja) = 0.8113  (4 filas)
  Entropia esperada Temperatura = 0.9056  ->  Ganancia = 0.0488
  H(Humedad = Alta) = 0.8113  (4 filas)
  H(Humedad = Baja) = 0.0000  (4 filas)
  Entropia esperada Humedad = 0.4056  ->  Ganancia = 0.5488

=== Ejercicio propuesto ===
H(S) = 0.9544
  H(Dificultad = Dificil) = 1.0000  (4 filas)
  H(Dificultad = Facil) = 0.8113  (4 filas)
  Entropia esperada Dificultad = 0.9056  ->  Ganancia = 0.0488
  H(Preparacion = Alta) = 0.0000  (4 filas)
  H(Preparacion = Baja) = 0.8113  (4 filas)
  Entropia esperada Preparacion = 0.4056  ->  Ganancia = 0.5488
```

## Practica tú
- Calcula a mano la entropía de 3 "Sí" y 1 "No".

  <details><summary>Ver respuesta</summary>

  H = −0.75·log2(0.75) − 0.25·log2(0.25) = 0.311 + 0.5 = **0.811**.

  </details>
