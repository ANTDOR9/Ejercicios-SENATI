# S04 · Recursividad

**Material:** Sesión 4 · Oracle 3-2

## La idea
Un método recursivo **se llama a sí mismo**. Siempre tiene un **caso base** (cuándo parar) y un **paso recursivo** (llamarse con un problema más pequeño).

## Archivos
- `Recursividad.java`: los 7 ejemplos de la sesión (sumatoria, Fibonacci con memoización, invertir cadena, búsqueda binaria, factorial, contar dígitos, suma de lista) + potencia

## Cómo ejecutar
Abre una terminal en esta carpeta:
```bash
javac Recursividad.java
java Recursividad
```

## Salida
```
1. Sumatoria(5)          = 15
2. Fibonacci(10)         = 55   Fibonacci(50) = 12586269025
3. Invertir("SENATI")    = ITANES
4. Buscar 23             = posicion 5
   Buscar 7              = posicion -1 (no existe)
5. Factorial(5)          = 120   Factorial(0) = 1
6. Digitos de 2026       = 4
7. Suma de {4, 8, 15}    = 27
8. Potencia 2^10         = 1024
```

## Practica tú
- Escribe `static int contarVocales(String s)` de forma recursiva.

  <details><summary>Ver respuesta</summary>

  Caso base: cadena vacía → 0. Paso: `(esVocal(s.charAt(0)) ? 1 : 0) + contarVocales(s.substring(1))`.

  </details>
