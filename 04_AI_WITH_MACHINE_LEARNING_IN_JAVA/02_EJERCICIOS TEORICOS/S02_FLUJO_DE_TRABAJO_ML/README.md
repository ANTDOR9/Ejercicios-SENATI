# S02 · Flujo de trabajo del Machine Learning

**Material:** Sesión 2 · Oracle 2-2 (CRISP-DM)

## La idea
Recorre todo el flujo con un modelo muy simple (un umbral de horas de estudio): recolectar → limpiar datos irreales → dividir en entrenamiento/validación/prueba → entrenar → evaluar → usar con un caso nuevo.

## Archivos
- `FlujoML.java`: flujo completo, comentado paso por paso

## Cómo ejecutar
Abre una terminal en esta carpeta:
```bash
javac FlujoML.java
java FlujoML
```

## Salida
```
Datos validos: 17 de 18
Train: 11  Validacion: 2  Prueba: 4
Mejor umbral: 4.5 horas (accuracy train = 0.9090909090909091)
Accuracy validacion: 1.0
Accuracy prueba:     1.0
Alumno con 5.8 h -> aprueba
```

## Practica tú
- Cambia la semilla `new Random(42)` por `new Random(7)`. ¿Cambia el mejor umbral? ¿Por qué?

  <details><summary>Ver respuesta</summary>

  Puede cambiar: cada semilla reparte distinto los datos entre entrenamiento y prueba. Por eso se evalúa con datos que el modelo no vio.

  </details>
