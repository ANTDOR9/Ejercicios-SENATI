// S05 - Recorridos de arboles binarios: preorden, inorden, postorden y por niveles
// Compilar: javac Recorridos.java   Ejecutar: java Recorridos
import java.util.LinkedList;
import java.util.Queue;

public class Recorridos {

    static class Nodo {
        int dato;
        Nodo izq, der;
        Nodo(int dato) { this.dato = dato; }
    }

    static Nodo insertar(Nodo n, int v) {
        if (n == null) return new Nodo(v);
        if (v < n.dato) n.izq = insertar(n.izq, v);
        else n.der = insertar(n.der, v);
        return n;
    }

    // Raiz -> Izquierdo -> Derecho
    static void preorden(Nodo n) {
        if (n == null) return;
        System.out.print(n.dato + " ");
        preorden(n.izq);
        preorden(n.der);
    }

    // Izquierdo -> Raiz -> Derecho (en un BST sale ordenado)
    static void inorden(Nodo n) {
        if (n == null) return;
        inorden(n.izq);
        System.out.print(n.dato + " ");
        inorden(n.der);
    }

    // Izquierdo -> Derecho -> Raiz
    static void postorden(Nodo n) {
        if (n == null) return;
        postorden(n.izq);
        postorden(n.der);
        System.out.print(n.dato + " ");
    }

    // Por niveles (BFS): se usa una cola
    static void porNiveles(Nodo raiz) {
        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            Nodo n = cola.poll();
            System.out.print(n.dato + " ");
            if (n.izq != null) cola.add(n.izq);
            if (n.der != null) cola.add(n.der);
        }
    }

    static void resolver(String titulo, int[] valores) {
        Nodo raiz = null;
        for (int v : valores) raiz = insertar(raiz, v);
        System.out.println("=== " + titulo + " ===");
        System.out.print("Preorden:    "); preorden(raiz); System.out.println();
        System.out.print("Inorden:     "); inorden(raiz); System.out.println();
        System.out.print("Postorden:   "); postorden(raiz); System.out.println();
        System.out.print("Por niveles: "); porNiveles(raiz); System.out.println();
        System.out.println();
    }

    public static void main(String[] args) {
        resolver("Ejemplo de la sesion", new int[]{10, 5, 15, 3, 7, 12, 18});
        resolver("Ejercicio 1", new int[]{25, 15, 35, 10, 20, 30, 40});
        resolver("Ejercicio 2", new int[]{40, 20, 60, 10, 30, 50, 70});
    }
}
