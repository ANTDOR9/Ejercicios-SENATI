# S05 · Recorrido de árboles binarios

**Material:** Sesión 5 · Oracle 3-3

## La idea
**Preorden:** raíz, izquierda, derecha. **Inorden:** izquierda, raíz, derecha (sale ordenado). **Postorden:** izquierda, derecha, raíz. **Por niveles:** de arriba hacia abajo con una cola.

## Archivos
- `Recorridos.java`: los cuatro recorridos con el ejemplo de la sesión y los 2 ejercicios propuestos

## Cómo ejecutar
Abre una terminal en esta carpeta:
```bash
javac Recorridos.java
java Recorridos
```

## Salida
```
=== Ejemplo de la sesion ===
Preorden:    10 5 3 7 15 12 18 
Inorden:     3 5 7 10 12 15 18 
Postorden:   3 7 5 12 18 15 10 
Por niveles: 10 5 15 3 7 12 18 

=== Ejercicio 1 ===
Preorden:    25 15 10 20 35 30 40 
Inorden:     10 15 20 25 30 35 40 
Postorden:   10 20 15 30 40 35 25 
Por niveles: 25 15 35 10 20 30 40 

=== Ejercicio 2 ===
Preorden:    40 20 10 30 60 50 70 
Inorden:     10 20 30 40 50 60 70 
Postorden:   10 30 20 50 70 60 40 
Por niveles: 40 20 60 10 30 50 70
```

## Practica tú
- Sin ejecutar: ¿cuál es el inorden de 50, 30, 70, 20, 40?

  <details><summary>Ver respuesta</summary>

  20 30 40 50 70 (en un BST el inorden siempre sale ordenado).

  </details>
