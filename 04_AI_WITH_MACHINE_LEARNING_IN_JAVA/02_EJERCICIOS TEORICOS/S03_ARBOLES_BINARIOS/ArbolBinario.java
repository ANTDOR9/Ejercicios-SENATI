// Arbol binario de busqueda (BST): menores a la izquierda, mayores a la derecha
public class ArbolBinario {
    private Nodo raiz;

    public void insertar(int valor) {
        raiz = insertar(raiz, valor);
    }

    // Recursivo: baja por el arbol hasta encontrar un lugar vacio
    private Nodo insertar(Nodo actual, int valor) {
        if (actual == null) return new Nodo(valor);
        if (valor < actual.dato) actual.izquierdo = insertar(actual.izquierdo, valor);
        else actual.derecho = insertar(actual.derecho, valor);
        return actual;
    }

    public boolean buscar(int valor) {
        Nodo actual = raiz;
        while (actual != null) {
            if (valor == actual.dato) return true;
            actual = valor < actual.dato ? actual.izquierdo : actual.derecho;
        }
        return false;
    }

    public boolean estaVacio() { return raiz == null; }

    public int contarNodos() { return contar(raiz); }
    private int contar(Nodo n) { return n == null ? 0 : 1 + contar(n.izquierdo) + contar(n.derecho); }

    // Altura contada en niveles (un solo nodo = 1)
    public int altura() { return altura(raiz); }
    private int altura(Nodo n) { return n == null ? 0 : 1 + Math.max(altura(n.izquierdo), altura(n.derecho)); }

    public void contarHojas() {
        System.out.println("Hojas: " + hojas(raiz).trim());
    }
    private String hojas(Nodo n) {
        if (n == null) return "";
        if (n.izquierdo == null && n.derecho == null) return n.dato + " ";
        return hojas(n.izquierdo) + hojas(n.derecho);
    }

    // Dibujo de lado: la raiz a la izquierda, los mayores arriba
    public void imprimir() { imprimir(raiz, ""); }
    private void imprimir(Nodo n, String sangria) {
        if (n == null) return;
        imprimir(n.derecho, sangria + "      ");
        System.out.println(sangria + "|-- " + n.dato);
        imprimir(n.izquierdo, sangria + "      ");
    }
}
