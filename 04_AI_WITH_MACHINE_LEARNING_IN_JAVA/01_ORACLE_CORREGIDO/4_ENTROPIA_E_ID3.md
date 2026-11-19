# Sección 4 · Entropía y árbol ID3

## 4-1 · Algoritmos de árboles de decisión
Los más conocidos: **ID3** (*Iterative Dichotomiser 3*), **C4.5** (su sucesor) y **CART**.

**ID3** construye el árbol de arriba hacia abajo y en cada paso elige el atributo que **mejor separa** los datos:
1. Si todos los ejemplos son de la misma clase → hoja con esa clase.
2. Si ya no quedan atributos → hoja con la clase más común.
3. Si no: elegir el atributo con **mayor ganancia de información**, crear una rama por cada valor y repetir el proceso con cada subconjunto (recursividad).

> "ID3" es el nombre del algoritmo. En la sesión 8 aparece como "IDE3" y se describe como un árbol con exactamente tres hijos por nodo, pero ID3 no tiene un número fijo de hijos: cada nodo tiene tantas ramas como valores tenga su atributo (Cielo tiene 3, Viento tiene 2).

## 4-2 · Entropía de la información
La entropía mide **la incertidumbre** (qué tan mezcladas están las clases):

```
H(S) = - suma( p(x) * log2 p(x) )
```

| Caso | Probabilidades | Entropía |
|---|---|---|
| Bolsa con 10 canicas verdes | p(verde) = 1 | 0 (sin sorpresa) |
| 5 verdes y 5 rojas | 0.5 y 0.5 | 1 (máxima con 2 clases) |
| Moneda normal | 0.5 y 0.5 | 1 |
| Moneda con 2 caras | 1 | 0 |

Calcular log2 con una calculadora normal: `log2(x) = log(x) / log(2)`. Por ejemplo, log2(0.5) = −1.

## 4-3 · Ejemplo resuelto: ¿se juega al aire libre?
14 días; 9 "Sí" y 5 "No".

```
H(S) = -(9/14)·log2(9/14) - (5/14)·log2(5/14) = 0.940
```

**Ganancia** de un atributo = H(S) − entropía ponderada de sus subconjuntos.

| Atributo | Ganancia |
|---|---|
| **Cielo (Outlook)** | **0.247** ← mayor, va a la raíz |
| Humedad | 0.152 |
| Viento | 0.048 |
| Temperatura | 0.029 |

Árbol final:
```
Cielo
 |-- Soleado -> Humedad: Alta -> No, Normal -> Si
 |-- Nublado -> Si
 |-- Lluvia  -> Viento: Debil -> Si, Fuerte -> No
```

> La traducción automática puso "Outlook" como "panorama" y "Mild" como "Leve". Aquí van como **Cielo** y **Templado**.

El mismo cálculo con el ejemplo de la sesión 7 y el ejercicio propuesto está en [S07_ENTROPIA](../02_EJERCICIOS/S07_ENTROPIA), y el árbol completo en [S08_ARBOL_ID3](../02_EJERCICIOS/S08_ARBOL_ID3).

## 4-4 · Crear el árbol ID3 en Java: un árbol NO binario
Cada nodo guarda una **lista de hijos** (no solo izquierdo y derecho).

### Clase `Node` corregida
En el PDF: `setdata` con minúscula (no existe), comillas tipográficas, y en `print` falta el objeto antes de `.print(...)`.

```java
import java.util.ArrayList;
import java.util.List;

public class Node {
    private List<Node> children = new ArrayList<>();
    private Node parent;
    private String data;

    public Node() { }

    public Node(String data) {
        setData(data);
    }

    public void setData(String data)    { this.data = data; }
    public String getData()             { return data; }
    public List<Node> getChildren()     { return children; }
    public Node getParent()             { return parent; }

    public void addChild(Node node) {
        node.parent = this;
        children.add(node);
    }

    public void removeChildren() {
        children = new ArrayList<>();
    }

    public void print(String prefix, boolean isTail) {
        System.out.println(prefix + (isTail ? "\\-- " : "|-- ") + data);
        for (int i = 0; i < children.size() - 1; i++) {
            children.get(i).print(prefix + (isTail ? "    " : "|   "), false);
        }
        if (children.size() > 0) {
            children.get(children.size() - 1).print(prefix + (isTail ? "    " : "|   "), true);
        }
    }
}
```

### Clase `Tree` y lectura del CSV (corregidas)
```java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Tree {
    private Node root;

    public Node getRoot()          { return root; }
    public void setRoot(Node root) { this.root = root; }
    public boolean isEmpty()       { return root == null; }
    public void print()            { root.print("", true); }

    // En el PDF faltaba declarar la variable lineArrayList
    public List<ArrayList<String>> loadCSV(String filepath) throws FileNotFoundException {
        List<ArrayList<String>> data = new ArrayList<>();
        Scanner scan = new Scanner(new File(filepath));
        while (scan.hasNextLine()) {
            String line = scan.nextLine();
            ArrayList<String> lineArrayList = new ArrayList<>(Arrays.asList(line.split(",")));
            data.add(lineArrayList);
        }
        scan.close();
        return data;
    }
}
```

También corrige: `node.put("Sunny", new Node("Humidity"));` (en el PDF falta un paréntesis) y `new HashMap<>()` en lugar de `new HashMap()`.
