# S08 · Árbol ID3

**Material:** Sesión 8 · Oracle 4-1 y 4-4

## La idea
ID3 elige el atributo con mayor ganancia, crea una rama por cada valor y **repite con cada grupo** (recursividad) hasta que todas las filas del grupo sean de la misma clase. Es un árbol **no binario**: un nodo puede tener 2, 3 o más hijos.

## Archivos
- `ID3.java`: construye e imprime el árbol para 3 datasets: asistencia (sesión 7), aprueba laboratorio (propuesto) y jugar al aire libre (Oracle 4-3)

## Cómo ejecutar
Abre una terminal en esta carpeta:
```bash
javac ID3.java
java ID3
```

## Salida
```
=== Asistencia (sesion 7) ===
Arbol: [Humedad]
  |-- Alta [Temperatura]
  |     |-- Alta -> No
  |     |-- Baja -> Si
  |-- Baja -> Si
Prediccion para Alta, Alta: No

=== Aprueba laboratorio (ejercicio propuesto) ===
Arbol: [Preparacion]
  |-- Alta -> Si
  |-- Baja [Dificultad]
  |     |-- Dificil -> No
  |     |-- Facil -> Si
Prediccion para Facil, Baja: Si

=== Jugar al aire libre (ejemplo Oracle 4-3) ===
Arbol: [Cielo]
  |-- Lluvia [Viento]
  |     |-- Debil -> Si
  |     |-- Fuerte -> No
  |-- Nublado -> Si
  |-- Soleado [Humedad]
  |     |-- Alta -> No
  |     |-- Normal -> Si
Prediccion para Soleado, Fresco, Normal, Fuerte: Si
```

## Practica tú
- En el dataset de asistencia, ¿qué predice el árbol para Temperatura Baja y Humedad Alta?

  <details><summary>Ver respuesta</summary>

  Va por Humedad = Alta → Temperatura = Baja → **Si**.

  </details>
