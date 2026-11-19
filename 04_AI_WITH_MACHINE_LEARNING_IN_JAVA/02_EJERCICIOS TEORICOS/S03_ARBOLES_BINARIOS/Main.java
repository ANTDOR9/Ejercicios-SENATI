// S03 - Construir arboles binarios de busqueda
// Parte A: los 5 "RESUELVE" de la sesion 3. Parte B: ejercicios 1 al 16 del documento del profesor.
// Compilar: javac *.java   Ejecutar: java Main
public class Main {

    static void resolver(String titulo, int[] valores) {
        ArbolBinario arbol = new ArbolBinario();
        for (int v : valores) arbol.insertar(v);
        System.out.println("=== " + titulo + " ===");
        arbol.imprimir();
        System.out.println("Nodos: " + arbol.contarNodos() + "  Altura (niveles): " + arbol.altura());
        arbol.contarHojas();
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] sesion3 = {
            {7, 1, 9, 4, 6, 8, 10}, {15, 10, 20, 8, 12, 17, 25}, {30, 20, 40, 10, 25, 35, 50},
            {6, 3, 9, 2, 5, 8, 10}, {12, 5, 18, 3, 10, 15, 20}
        };
        for (int i = 0; i < sesion3.length; i++) resolver("Sesion 3 - Resuelve " + (i + 1), sesion3[i]);

        int[][] ejercicios = {
            {50, 12, 35}, {16, 80, 120}, {40, 20, 60}, {100, 50, 150},
            {30, 15, 45, 10}, {70, 25, 90, 15, 40},
            {50, 25, 75, 10, 30, 60, 90}, {80, 40, 120, 20, 60, 100, 140},
            {45, 22, 67, 11, 30, 55, 80}, {90, 50, 120, 35, 70, 110, 150},
            {60, 30, 90, 15, 45, 75, 105, 5}, {100, 70, 150, 50, 85, 130, 170, 40, 60},
            {75, 40, 100, 20, 60, 90, 120, 10, 30, 50, 70},
            {200, 100, 300, 50, 150, 250, 350, 25, 75, 125, 175},
            {90, 45, 135, 20, 60, 110, 160, 10, 30, 55, 70, 100, 120},
            {150, 80, 220, 40, 100, 180, 250, 20, 60, 90, 120, 170, 200}
        };
        for (int i = 0; i < ejercicios.length; i++) resolver("Ejercicio " + (i + 1), ejercicios[i]);
    }
}
