# Sección 1 · Introducción a la IA y a los datos

## 1-1 · Presentación del curso
El curso enseña los fundamentos de IA y Machine Learning usando **Java**. Se centra en **aprendizaje supervisado** y en **clasificación**, y termina construyendo un árbol de decisión **ID3** desde cero.

## 1-2 · ¿Qué es la IA?
- **Inteligencia artificial (IA):** intentar construir máquinas capaces de simular el comportamiento inteligente humano.
- **Machine Learning (ML):** "la ciencia de hacer que las computadoras actúen sin ser programadas explícitamente" (Stanford). El ML es uno de los bloques con los que se construye la IA, pero no el único (también está el Deep Learning, por ejemplo).
- **Test de Turing (1950):** un evaluador conversa por texto con una persona y una máquina. Si no puede distinguir cuál es la máquina, la máquina pasa la prueba.
- **¿Inteligencia o fuerza bruta?** Una computadora que juega ajedrez revisando millones de jugadas usa poder de cálculo. Si aprende de las partidas y mejora con la práctica, eso ya es aprendizaje automático.

**Programación tradicional vs. ML** (sesión 1):

| Programación tradicional | Machine Learning |
|---|---|
| Datos + Algoritmo → Resultados | Datos + Resultados → Algoritmo (modelo) |

### Data exhaust (rastro de datos)
En el original en inglés, *data exhaust* es **el rastro de datos que dejas durante el día**: el GPS de tu celular, lo que compras, los pasajes que reservas. Ese rastro es una de las razones del crecimiento del ML.

> La traducción automática lo puso como "agotamiento de datos" o "escape de datos". En la sesión 1, "agotamiento de datos" se explica como datos insuficientes para que el modelo generalice. Son dos ideas distintas: conoce las dos y usa la del profe en las evaluaciones.

## 1-3 · Datos e información
- **Dato:** viene del latín *datum*, "algo que se da". Es el hecho o número suelto, sin interpretar. Ej.: `23`, `rojo`, `10:30`.
- **Información:** los datos puestos en contexto para que tengan significado. Ej.: "A las 10:30 la temperatura fue de 23 °C y el semáforo estaba en rojo".

Ejercicio del PDF (resuelto):

| Escenario | Dato | Información |
|---|---|---|
| Todas las notas de los alumnos | ✓ | |
| Promedio de las notas | | ✓ |
| País de cada visitante de una web | ✓ | |
| Total de visitantes por país | | ✓ |
| Total de ventas por día | | ✓ |
| Fecha y hora de una venta | ✓ | |
| Datos del alumno en la ficha de matrícula | ✓ | |
| Dirección del alumno impresa en una etiqueta | | ✓ |

## 1-4 · Categorizar datos

**Aprendizaje supervisado:** los datos traen la respuesta (etiqueta). Hay dos tipos de columnas:
- **Independientes (predictores):** lo que se usa para decidir. Ej.: edad, tiene trabajo, tiene casa, historial crediticio.
- **Dependiente (objetivo):** lo que se quiere predecir. Ej.: ¿se aprueba el préstamo?

| Edad | Tiene trabajo | Tiene casa | Historial | ¿Aprobado? |
|---|---|---|---|---|
| Joven | No | No | Regular | No |
| Joven | Sí | No | Bueno | Sí |
| Media | Sí | Sí | Excelente | Sí |
| Mayor | No | No | Regular | No |

- **Generalización:** responder bien con datos nuevos.
- **Sobreajuste (overfitting):** el modelo se aprende de memoria los datos de entrenamiento y falla con datos nuevos.

**Aprendizaje no supervisado:** los datos **no** traen etiqueta; el algoritmo busca la estructura solo (ej.: K-Means).

**Clasificación vs. regresión:**

| | Clasificación | Regresión |
|---|---|---|
| Predice | una clase (valor discreto) | un número real |
| Ejemplo | ¿Lloverá mañana? Sí/No | ¿Cuántos mm lloverá? |

Una regresión se puede convertir en clasificación con rangos: lluvia < 2 mm = "seco", ≥ 2 mm = "lluvioso".

**Según su naturaleza** (sesión 1):
- Cualitativos: **nominales** (sin orden: rojo, azul) y **ordinales** (con orden: bajo, medio, alto).
- Cuantitativos: **discretos** (se cuentan: número de hijos) y **continuos** (se miden: peso, tiempo).

**Según su origen:** estructurados (tablas), no estructurados (texto, imágenes, audio) y semiestructurados (JSON, XML, logs).
