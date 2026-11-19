// S09 - KNN en 1D y 2D, con y sin normalizacion min-max (ejercicios del profesor)
// Pasos: 1) distancias  2) ordenar  3) votar con los k mas cercanos
// Compilar: javac KNN.java   Ejecutar: java KNN
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class KNN {

    static double distancia(double[] a, double[] b) {
        double suma = 0;
        for (int i = 0; i < a.length; i++) suma += Math.pow(a[i] - b[i], 2);
        return Math.sqrt(suma);
    }

    static String clasificar(String titulo, String[] nombres, double[][] puntos, String[] clases, double[] p, int k) {
        System.out.println("=== " + titulo + "  (P = " + Arrays.toString(p) + ", k = " + k + ") ===");
        Integer[] orden = new Integer[puntos.length];
        double[] d = new double[puntos.length];
        for (int i = 0; i < puntos.length; i++) {
            orden[i] = i;
            d[i] = distancia(puntos[i], p);
        }
        Arrays.sort(orden, Comparator.comparingDouble(i -> d[i]));

        Map<String, Integer> votos = new HashMap<>();
        for (int j = 0; j < orden.length; j++) {
            int i = orden[j];
            String marca = j < k ? "  <- vota" : "";
            System.out.printf("  %d. %s %-14s d = %.2f  %s%s%n", j + 1, nombres[i], Arrays.toString(puntos[i]), d[i], clases[i], marca);
            if (j < k) votos.merge(clases[i], 1, Integer::sum);
        }
        String ganador = votos.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
        System.out.println("  Votos: " + votos + "  ->  P es " + ganador);
        System.out.println();
        return ganador;
    }

    // Min-max: (x - min) / (max - min) deja todo entre 0 y 1
    static double[][] normalizar(double[][] puntos, double[] p, double[] pNormalizado) {
        int dims = p.length;
        double[][] r = new double[puntos.length][dims];
        for (int c = 0; c < dims; c++) {
            double min = Double.MAX_VALUE, max = -Double.MAX_VALUE;
            for (double[] x : puntos) { min = Math.min(min, x[c]); max = Math.max(max, x[c]); }
            for (int i = 0; i < puntos.length; i++) r[i][c] = (puntos[i][c] - min) / (max - min);
            pNormalizado[c] = (p[c] - min) / (max - min);
        }
        return r;
    }

    public static void main(String[] args) {
        String[] abcd = {"A", "B", "C", "D"};

        clasificar("Ejercicio 1 (2D)", abcd, new double[][]{{1, 1}, {2, 1}, {4, 3}, {5, 4}},
                new String[]{"Rojo", "Rojo", "Azul", "Azul"}, new double[]{3, 2}, 3);

        clasificar("Ejercicio 2 (2D)", abcd, new double[][]{{1, 2}, {2, 2}, {4, 3}, {6, 5}},
                new String[]{"Gato", "Gato", "Perro", "Perro"}, new double[]{3, 3}, 3);

        double[][] x1 = {{10}, {20}, {30}, {50}};
        String[] c1 = {"Rojo", "Rojo", "Azul", "Azul"};
        clasificar("Ejercicio 3 (1D, datos originales)", abcd, x1, c1, new double[]{25}, 3);
        double[] pn = new double[1];
        double[][] x1n = normalizar(x1, new double[]{25}, pn);
        clasificar("Ejercicio 3 (1D, normalizado min-max)", abcd, x1n, c1, pn, 3);

        clasificar("Ejercicio 4 (1D)", abcd, new double[][]{{0}, {10}, {30}, {40}},
                new String[]{"Rojo", "Rojo", "Azul", "Azul"}, new double[]{25}, 3);

        clasificar("Clase: alumnos (X)", new String[]{"A", "B", "C", "D", "E", "F"},
                new double[][]{{1, 1}, {2, 2}, {3, 1}, {4, 4}, {5, 4}, {4, 5}},
                new String[]{"0", "0", "0", "1", "1", "1"}, new double[]{3, 3}, 3);
    }
}
