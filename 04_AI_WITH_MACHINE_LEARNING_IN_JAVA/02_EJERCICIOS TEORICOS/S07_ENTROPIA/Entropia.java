// S07 - Entropia y ganancia de informacion (base del arbol ID3)
// H(S) = - suma( p * log2(p) )
// Compilar: javac Entropia.java   Ejecutar: java Entropia
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeSet;
import java.util.Map;

public class Entropia {

    static double log2(double x) { return Math.log(x) / Math.log(2); }

    // Entropia de una lista de etiquetas (ultima columna)
    static double entropia(String[][] filas) {
        Map<String, Integer> conteo = new HashMap<>();
        for (String[] f : filas) conteo.merge(f[f.length - 1], 1, Integer::sum);
        double h = 0;
        for (int c : conteo.values()) {
            double p = (double) c / filas.length;
            h -= p * log2(p);
        }
        return h;
    }

    // Filas que tienen cierto valor en una columna
    static String[][] filtrar(String[][] filas, int col, String valor) {
        List<String[]> r = new ArrayList<>();
        for (String[] f : filas) if (f[col].equals(valor)) r.add(f);
        return r.toArray(new String[0][]);
    }

    // Valores distintos de una columna (ordenados)
    static TreeSet<String> valores(String[][] filas, int col) {
        TreeSet<String> s = new TreeSet<>();
        for (String[] f : filas) s.add(f[col]);
        return s;
    }

    static void analizar(String titulo, String[] columnas, String[][] filas) {
        System.out.println("=== " + titulo + " ===");
        double hS = entropia(filas);
        System.out.printf("H(S) = %.4f%n", hS);
        for (int col = 0; col < columnas.length - 1; col++) {
            double esperada = 0;
            for (String valor : valores(filas, col)) {
                String[][] sub = filtrar(filas, col, valor);
                double h = entropia(sub);
                esperada += (double) sub.length / filas.length * h;
                System.out.printf("  H(%s = %s) = %.4f  (%d filas)%n", columnas[col], valor, h, sub.length);
            }
            System.out.printf("  Entropia esperada %s = %.4f  ->  Ganancia = %.4f%n", columnas[col], esperada, hS - esperada);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String[] cols1 = {"Temperatura", "Humedad", "Asiste"};
        String[][] sesion = {
            {"Alta", "Alta", "No"}, {"Alta", "Baja", "Si"}, {"Baja", "Alta", "Si"}, {"Baja", "Baja", "Si"},
            {"Alta", "Alta", "No"}, {"Baja", "Baja", "Si"}, {"Alta", "Baja", "Si"}, {"Baja", "Alta", "No"}
        };
        analizar("Ejemplo de la sesion 7", cols1, sesion);

        String[] cols2 = {"Dificultad", "Preparacion", "Aprueba"};
        String[][] propuesto = {
            {"Dificil", "Alta", "Si"}, {"Dificil", "Baja", "No"}, {"Facil", "Alta", "Si"}, {"Facil", "Baja", "Si"},
            {"Dificil", "Alta", "Si"}, {"Facil", "Baja", "No"}, {"Dificil", "Baja", "No"}, {"Facil", "Alta", "Si"}
        };
        analizar("Ejercicio propuesto", cols2, propuesto);
    }
}
