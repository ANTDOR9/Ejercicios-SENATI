# EJERCICIO 3: entrenar embeddings y ver cómo se agrupan
import tensorflow as tf
from tensorflow import keras
from tensorflow.keras import layers
import numpy as np
import matplotlib.pyplot as plt

# Frases cortas con su sentimiento: 1 = positivo, 0 = negativo
frases = ["genial excelente buenisima", "pesima horrible terrible"]
etiquetas = np.array([1, 0])

# Convertimos palabras a números (tokenizar)
tok = keras.preprocessing.text.Tokenizer()
tok.fit_on_texts(frases)

X = keras.preprocessing.sequence.pad_sequences(
    tok.texts_to_sequences(frases)
)

vocab_size = len(tok.word_index) + 1

# Modelo: Embedding, promedio y salida binaria
modelo = keras.Sequential([
    layers.Embedding(vocab_size, 2),
    layers.GlobalAveragePooling1D(),
    layers.Dense(1, activation="sigmoid")
])

modelo.compile(
    optimizer="adam",
    loss="binary_crossentropy"
)

modelo.fit(X, etiquetas, epochs=100, verbose=0)

# Extraemos los embeddings entrenados
tabla = modelo.layers[0].get_weights()[0]
positivas = {"genial", "excelente", "buenisima"}

# Graficamos las palabras
plt.figure(figsize=(6, 5))

for palabra, idx in tok.word_index.items():
    x, y = tabla[idx]

    color = "green" if palabra in positivas else "red"

    plt.scatter(x, y, c=color, s=100)
    plt.annotate(
        palabra,
        (x, y),
        xytext=(5, 5),
        textcoords="offset points"
    )

plt.title("Embeddings aprendidos")
plt.xlabel("Dimensión 1")
plt.ylabel("Dimensión 2")
plt.grid(True, alpha=0.3)
plt.show()