# S03 · Árboles binarios

**Material:** Sesión 3 · Oracle 3-1 · Ejercicios de Árboles Binarios (docx)

## La idea
En un **árbol binario de búsqueda** el primer número es la raíz; cada número nuevo baja a la **izquierda si es menor** y a la **derecha si es mayor**, hasta encontrar un lugar vacío.

## Archivos
- `Nodo.java`: el nodo (dato, izquierdo, derecho)
- `ArbolBinario.java`: insertar, buscar, contar nodos, altura, hojas y dibujar
- `Main.java`: resuelve los 5 "RESUELVE" de la sesión 3 y los ejercicios 1 al 16 del documento
- `ArbolExpresion.java`: ejercicios 17 al 28: árboles de expresiones algebraicas

## Cómo ejecutar
Abre una terminal en esta carpeta:
```bash
javac *.java
java Main
java ArbolExpresion
```

**Cómo leer el dibujo:** el árbol sale "acostado". La raíz está a la izquierda, lo que está **arriba** es el lado derecho (mayores) y lo que está **abajo** es el izquierdo (menores). Gíralo 90° a la derecha y lo verás como en el cuaderno.

**Árboles de expresiones (17 al 28):** los operadores van en los nodos y las letras en las hojas. Primero se resuelve lo que está entre paréntesis, y `*` y `/` van antes que `+` y `-`.

## Salida
```
=== Sesion 3 - Resuelve 1 ===
            |-- 10
      |-- 9
            |-- 8
|-- 7
                  |-- 6
            |-- 4
      |-- 1
Nodos: 7  Altura (niveles): 4
Hojas: 6 8 10

=== Sesion 3 - Resuelve 2 ===
            |-- 25
      |-- 20
            |-- 17
|-- 15
            |-- 12
      |-- 10
            |-- 8
Nodos: 7  Altura (niveles): 3
Hojas: 8 12 17 25

=== Sesion 3 - Resuelve 3 ===
            |-- 50
...
```

## Practica tú
- Dibuja a mano el árbol de 8, 3, 10, 1, 6, 14, 4, 7 y luego compruébalo agregándolo en `Main.java`.

  <details><summary>Ver respuesta</summary>

  Raíz 8; izquierda 3 (con 1 y 6; el 6 tiene 4 y 7); derecha 10 (con 14 a la derecha).

  </details>
