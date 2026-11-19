# S06 · Juego Sí/No (árbol de decisión manual)

**Material:** Sesión 6 · Oracle 3-4

## La idea
Cada nodo es una **pregunta**; según respondas "si" o "no" bajas a un hijo u otro hasta llegar a una **hoja**, que es la respuesta. Es el árbol de animales de la sesión.

## Archivos
- `JuegoSiNo.java`: arbol de preguntas y partida interactiva

## Cómo ejecutar
Abre una terminal en esta carpeta:
```bash
javac JuegoSiNo.java
java JuegoSiNo
```

Ejemplo de partida respondiendo **si, no, si**:

## Salida
```
Piensa en un animal y responde.
Es un animal terrestre? (si/no): Es un mamifero? (si/no): Es un reptil? (si/no): Es una serpiente!
```

## Practica tú
- Agrega una pregunta para distinguir entre "un tigre" y "un leon" (por ejemplo, "Tiene rayas?").

  <details><summary>Ver respuesta</summary>

  Reemplaza la hoja `new Nodo("un tigre")` por `new Nodo("Tiene rayas?", new Nodo("un tigre"), new Nodo("un leon"))`.

  </details>
