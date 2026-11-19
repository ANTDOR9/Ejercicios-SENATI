# Sección 2 · ¿Por qué ahora? y flujo de trabajo del ML

## 2-1 · ¿Por qué la IA crece ahora?
1. **Abundancia de datos:** casi todo lo que hacemos queda registrado (el *data exhaust*). El ML convierte ese big data en información.
2. **Poder de cómputo:** GPU y la nube procesan enormes cantidades de datos rápido. Un iPhone 4 tiene 2.7 veces el poder del supercomputador Cray-2 de 1985.
3. **Nuevos algoritmos:** redes neuronales profundas.
4. **Herramientas abiertas** (sesión 2): scikit-learn, TensorFlow, PyTorch; en Java, Weka, Deeplearning4j o Tribuo.

## 2-2 · Flujo de trabajo: modelo CRISP-DM
**CRISP-DM** (*Cross-Industry Standard Process for Data Mining*) tiene 6 etapas y es un ciclo: después de evaluar se puede volver a empezar.

| # | Etapa | Pregunta clave | Ejemplo: préstamos de un banco |
|---|---|---|---|
| 1 | Entender el negocio | ¿Qué pregunta hay que responder? | ¿Aprobamos esta solicitud? |
| 2 | Entender los datos | ¿De dónde salen los datos? | Historial de solicitudes anteriores y su resultado |
| 3 | Preparar los datos | ¿Qué datos se necesitan? | Sueldo, tiempo de contrato, otras deudas, historial crediticio |
| 4 | Modelar | ¿Qué técnica de ML usamos? | Un árbol de decisión, por ejemplo |
| 5 | Evaluar | ¿Funcionó bien? | Medir con datos de entrenamiento y de prueba |
| 6 | Desplegar | Poner la solución en uso | Integrarlo al sistema del banco |

La sesión 2 lo cuenta con estos pasos: definir el problema → recolectar datos → preparar datos → dividir (entrenamiento, validación, prueba) → elegir el modelo → entrenar → evaluar → implementar y monitorear.

En la sesión se relaciona cada modelo con una forma de pensar: **la regresión busca la causa, el árbol busca la estructura y la red neuronal busca la conexión**.
