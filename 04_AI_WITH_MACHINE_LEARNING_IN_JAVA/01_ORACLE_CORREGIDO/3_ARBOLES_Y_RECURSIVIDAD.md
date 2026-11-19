# Sección 3 · Árboles binarios, recursividad, recorridos y juego Sí/No

## 3-1 · Árboles binarios
- **Nodo:** guarda un dato y referencias a sus hijos.
- **Árbol binario:** cada nodo tiene **como máximo dos hijos**: izquierdo y derecho.
- **Raíz:** el nodo de arriba, sin padre. **Hoja:** nodo sin hijos (sus referencias son `null`).
- **Padre, hijo y hermano:** en el árbol 1 → (2, 3), 1 es padre de 2 y 3, y 2 y 3 son hermanos.
- **Profundidad** de un nodo: cuántos pasos hay desde la raíz. **Altura:** el camino más largo hasta una hoja.

```
         Nodo
  Izquierdo | Dato | Derecho
```

### Clase `Node` corregida (con `}` final, que faltaba en el PDF)
```java
public class Node {
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }

    public void setLeft(Node node)  { left = node; }
    public void setRight(Node node) { right = node; }
    public Node getLeft()           { return left; }
    public Node getRight()          { return right; }
    public int getData()            { return data; }   // la tabla del PDF dice "void getData()": debe ser int
    public void setData(int data)   { this.data = data; }
}
```

## 3-2 · Recursividad
Un método **recursivo** se llama a sí mismo. Siempre necesita:
1. **Caso base:** la condición que lo detiene (si no existe, hay recursión infinita y `StackOverflowError`).
2. **Paso recursivo:** se llama a sí mismo con un problema más pequeño.

```java
// Potencia: versión iterativa
public static int power(int a, int n) {
    int result = 1;
    for (int i = 0; i < n; i++) {
        result *= a;
    }
    return result;
}

// Potencia: versión recursiva
public static int powerRec(int a, int n) {
    if (n == 0) {
        return 1;                       // caso base
    }
    return a * powerRec(a, n - 1);      // paso recursivo
}

// Factorial corregido: en el PDF el caso base es n == 1, y factorial(0) nunca termina
public static int factorial(int n) {
    if (n == 0) {
        return 1;
    }
    return n * factorial(n - 1);
}

// Fibonacci: en Java los metodos van en minuscula (fibonacci, no Fibonacci)
public static int fibonacci(int x) {
    if (x == 0 || x == 1) {
        return x;
    }
    return fibonacci(x - 1) + fibonacci(x - 2);
}
```

| Ventajas | Desventajas |
|---|---|
| Código más corto y fácil de leer | Cada llamada ocupa memoria en la pila |
| Natural para árboles y problemas que se dividen | Puede ser más lento que un bucle (Fibonacci repite cálculos) |

**Memoización:** guardar resultados ya calculados (en un `HashMap`) para no repetirlos. Ver [S04](../02_EJERCICIOS/S04_RECURSIVIDAD).

## 3-3 · Recorridos de árboles

| Recorrido | Orden | Uso |
|---|---|---|
| Preorden | Raíz → Izquierdo → Derecho | Copiar el árbol, notación prefija |
| Inorden | Izquierdo → Raíz → Derecho | En un BST devuelve los datos ordenados |
| Postorden | Izquierdo → Derecho → Raíz | Notación postfija, borrar el árbol |
| Por niveles | Nivel por nivel, de izquierda a derecha | Búsqueda en anchura (BFS) |

> La traducción automática puso "post-order" como "posterior al pedido" y "pre-order" como "pedido anticipado". Son **postorden** y **preorden**.

### Métodos corregidos (dentro de la clase `Node`)
En el PDF faltaba el `if (node == null)` antes de cada `return;`.

```java
void printPreorder(Node node) {
    if (node == null) return;
    System.out.print(node.data + " ");
    printPreorder(node.left);
    printPreorder(node.right);
}

void printInorder(Node node) {
    if (node == null) return;
    printInorder(node.left);
    System.out.print(node.data + " ");
    printInorder(node.right);
}

void printPostorder(Node node) {
    if (node == null) return;
    printPostorder(node.left);
    printPostorder(node.right);
    System.out.print(node.data + " ");
}
```

### Dibujar el árbol (corregido)
En el PDF las comillas son tipográficas (`“ ”`) y Java no las acepta; además se devuelve un `String` sin usarlo.

```java
public void print() {
    print("", true);
}

public void print(String prefix, boolean isTail) {
    if (right != null) {
        right.print(prefix + (isTail ? "|   " : "    "), false);
    }
    System.out.println(prefix + (isTail ? "\\-- " : "/-- ") + data);
    if (left != null) {
        left.print(prefix + (isTail ? "    " : "|   "), true);
    }
}
```

### Clase `BTree` corregida
En el PDF, `search` falla si el árbol está vacío y los nombres no coinciden (`printInorder` vs. `printInOrder`).

```java
public class BTree {
    private Node root;

    public BTree() { root = null; }

    public Node getRoot()           { return root; }
    public void setRoot(Node root)  { this.root = root; }
    public boolean isEmpty()        { return root == null; }

    public boolean search(int data) { return search(root, data); }

    private boolean search(Node node, int data) {
        if (node == null) return false;
        if (node.getData() == data) return true;
        return search(node.getLeft(), data) || search(node.getRight(), data);
    }

    public int countNodes() { return countNodes(root); }

    private int countNodes(Node node) {
        if (node == null) return 0;
        return 1 + countNodes(node.getLeft()) + countNodes(node.getRight());
    }

    public void printInorder()   { root.printInorder(root);   System.out.println(); }
    public void printPreorder()  { root.printPreorder(root);  System.out.println(); }
    public void printPostorder() { root.printPostorder(root); System.out.println(); }
    public void print()          { root.print(); }
}
```

## 3-4 · Juego Sí/No y árboles de decisión
- Un **árbol de decisión** hace preguntas; cada respuesta lleva a otra pregunta o a un resultado (hoja).
- El juego Sí/No es un árbol de decisión hecho **a mano** (como las 20 preguntas).
- **Problema del árbol manual:** no sabemos qué pregunta conviene hacer primero. Si para adivinar un perro primero preguntamos "¿ladra?", llegamos más rápido.
- Hacerlo a mano con 14 filas ya cuesta; con 1000 es imposible. Por eso existen algoritmos que eligen la mejor pregunta usando la **entropía** (sección 4).

Implementación: [S06_JUEGO_SI_NO](../02_EJERCICIOS/S06_JUEGO_SI_NO).
