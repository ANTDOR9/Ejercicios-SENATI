# Erratas del material

## 1. Errores de la traducción automática (PDF en español)
La traducción tradujo palabras clave de Java y términos técnicos. **Nunca copies código del PDF en español.**

| Dice el PDF en español | Original en inglés | Correcto |
|---|---|---|
| `Nodo de clase pública {` | `public class Node {` | `public class Node {` |
| `nulo` | `null` | `null` |
| `vacío`, `público vacío` | `void`, `public void` | `void`, `public void` |
| `devolver`, `retorno` | `return` | `return` |
| `si (...)`, `para (...)` | `if (...)`, `for (...)` | `if`, `for` |
| `cadena`, `Cadena` | `String` | `String` |
| `nueva ArrayList`, `nuevo HashMap` | `new ArrayList`, `new HashMap` | `new` |
| `Lista privada<Nodo> niños` | `private List<Node> children` | hijos (`children`) |
| "Bien" (en el diagrama del nodo) | Right | Derecho |
| "recorrido posterior al pedido" | post-order traversal | recorrido en postorden |
| "recorrido de pedido anticipado" | pre-order traversal | recorrido en preorden |
| "panorama" | Outlook | Cielo / pronóstico |
| "Leve" | Mild | Templado |
| "agotamiento de datos" / "escape de datos" | data exhaust | rastro de datos (huella digital) |
| "Dicotomizador iterativo 3" | Iterative Dichotomiser 3 | ID3 (se deja el nombre en inglés) |

## 2. Errores de código en el original de Oracle (también en inglés)

| Lección | Error | Corrección |
|---|---|---|
| 3-1 | Falta la `}` que cierra la clase `Node` | Agregarla |
| 3-1 | La tabla dice `void getData()` | `int getData()` |
| 3-2 | `factorial` con caso base `n == 1`: `factorial(0)` no termina | Caso base `n == 0` devuelve 1 |
| 3-2 | Método `Fibonacci` con mayúscula | Por convención, `fibonacci` |
| 3-3 | `return;` sin el `if (node == null)` que lo controla | Agregar la condición |
| 3-3 | Comillas tipográficas `“\\-- "` en `print` | Comillas rectas `"\\-- "` |
| 3-3 | `search` lanza error si el árbol está vacío | Comprobar `node == null` primero |
| 3-3 | Se llama `printInOrder` pero el método es `printInorder` | Usar el mismo nombre |
| 4-4 | `setdata(data)` | `setData(data)` |
| 4-4 | `.print(...)` sin objeto delante | `children.get(children.size() - 1).print(...)` |
| 4-4 | `node.put(“Sunny”,new Node(“Humidity”);` | `node.put("Sunny", new Node("Humidity"));` |
| 4-4 | `lineArrayList` usada sin declarar | `ArrayList<String> lineArrayList = new ArrayList<>(...)` |

## 3. Detalles de las diapositivas de clase

| Sesión | Detalle | Aclaración |
|---|---|---|
| 1 | "Inteligencia Aritificial" | Inteligencia Artificial |
| 3 | "La altura del árbol es 3" para el árbol 4 / 2, 6 / 1, 3, 5, 7 | Son 3 **niveles**. Contando aristas (pasos), la altura es 2. Aclara con el profe cuál usa |
| 5 | Las diapositivas de inorden y postorden dicen "Resultado del recorrido en preorden" | Es el resultado del recorrido inorden y postorden |
| 7 y 8 | "IDE3" | El algoritmo se llama **ID3** (Iterative Dichotomiser 3) |
| 8 | "Árbol IDE3: cada nodo tiene exactamente tres hijos" | ID3 no tiene un número fijo de hijos: cada nodo tiene una rama por cada valor del atributo |
| 1 | "Agotamiento de datos" como falta de datos para generalizar | En Oracle, *data exhaust* es el rastro de datos que dejamos. Usa la definición del profe en las evaluaciones |
