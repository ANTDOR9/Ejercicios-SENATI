# Material complementario (4.º semestre)

Material enviado por el profesor para repasar redes neuronales y embeddings.

| Carpeta | Contenido |
|---|---|
| [01_TALLERES_CLASIFICACION](01_TALLERES_CLASIFICACION) | Taller 1: clasificación binaria (¿aprueba o reprueba?) · Taller 2: clasificación multiclase (recomendador de bebidas). Cada uno tiene versión **Docente** (resuelta) y **Estudiante** (para completar) |
| [02_EMBEDDINGS_SIMPLE](02_EMBEDDINGS_SIMPLE) | 1) por qué one-hot no captura significado · 2) qué es una capa Embedding · 3) entrenar embeddings y graficarlos |

> En `3_entrenar_y_ver.py`, `keras.preprocessing.text.Tokenizer` no está disponible en Keras 3 (TensorFlow 2.16 o superior). Si da error, usa `tf.keras.layers.TextVectorization` o instala `tf-keras`.
