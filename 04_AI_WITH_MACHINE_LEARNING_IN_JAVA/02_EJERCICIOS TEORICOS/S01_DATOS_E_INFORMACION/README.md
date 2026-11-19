# S01 · Datos e información

**Material:** Sesión 1 · Oracle 1-3 y 1-4

## La idea
Un **dato** es un valor suelto ("23", "rojo"); la **información** es ese dato con contexto. Los datos se clasifican en **cualitativos** (nominales u ordinales) y **cuantitativos** (discretos o continuos).

## Archivos
- `TiposDeDatos.java`: clasifica datos según su naturaleza y convierte datos sueltos en información

## Cómo ejecutar
Abre una terminal en esta carpeta:
```bash
javac TiposDeDatos.java
java TiposDeDatos
```

## Salida
```
DATO               VALOR        TIPO
color              rojo         Cualitativo nominal
talla              mediana      Cualitativo ordinal
numero de hijos    2            Cuantitativo discreto
peso (kg)          68.5         Cuantitativo continuo
nivel de ingles    intermedio   Cualitativo ordinal
edad               23           Cuantitativo discreto

Datos sueltos: 10:30, 23, rojo
Informacion:   A las 10:30 la temperatura fue de 23 grados y el semaforo estaba en rojo.
```

## Practica tú
- Agrega a la tabla `{"estado civil", "soltero", "no"}` y `{"temperatura", "18.4", "no"}`. ¿Qué tipo sale para cada uno?

  <details><summary>Ver respuesta</summary>

  Cualitativo nominal y cuantitativo continuo.

  </details>
