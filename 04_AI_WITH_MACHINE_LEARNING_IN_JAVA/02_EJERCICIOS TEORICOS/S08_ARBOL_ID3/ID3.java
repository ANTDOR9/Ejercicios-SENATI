// S08 - Arbol ID3 sencillo: elige siempre el atributo con mayor ganancia
// Arbol NO binario: cada nodo puede tener tantos hijos como valores tenga el atributo.
// Compilar: javac ID3.java   Ejecutar: java ID3
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class ID3 {

    static class Nodo {
        String texto;                                   // atributo o clase final
        Map<String, Nodo> hijos = new LinkedHashMap<>(); // valor del atributo -> hijo
        Nodo(String texto) { this.texto = texto; }
    }

    static double log2(double x) { return Math.log(x) / Math.log(2); }

    static double entropia(List<String[]> filas) {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        for (String[] f : filas) conteo.merge(f[f.length - 1], 1, Integer::sum);
        double h = 0;
        for (int c : conteo.values()) {
            double p = (double) c / filas.size();
            h -= p * log2(p);
        }
        return h;
    }

    static List<String[]> filtrar(List<String[]> filas, int col, String valor) {
        List<String[]> r = new ArrayList<>();
        for (String[] f : filas) if (f[col].equals(valor)) r.add(f);
        return r;
    }

    static String claseMayoritaria(List<String[]> filas) {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        for (String[] f : filas) conteo.merge(f[f.length - 1], 1, Integer::sum);
        return conteo.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
    }

    static Nodo construir(List<String[]> filas, String[] columnas, List<Integer> disponibles) {
        // Caso base 1: todas las filas tienen la misma clase -> hoja
        if (entropia(filas) == 0) return new Nodo(filas.get(0)[filas.get(0).length - 1]);
        // Caso base 2: no quedan atributos -> hoja con la clase mas comun
        if (disponibles.isEmpty()) return new Nodo(claseMayoritaria(filas));

        // Elegir el atributo con mayor ganancia de informacion
        int mejor = -1;
        double mejorGanancia = -1;
        for (int col : disponibles) {
            double esperada = 0;
            for (String v : valores(filas, col)) {
                List<String[]> sub = filtrar(filas, col, v);
                esperada += (double) sub.size() / filas.size() * entropia(sub);
            }
            double ganancia = entropia(filas) - esperada;
            if (ganancia > mejorGanancia) { mejorGanancia = ganancia; mejor = col; }
        }

        Nodo nodo = new Nodo(columnas[mejor]);
        List<Integer> resto = new ArrayList<>(disponibles);
        resto.remove(Integer.valueOf(mejor));
        for (String v : valores(filas, mejor)) {
            nodo.hijos.put(v, construir(filtrar(filas, mejor, v), columnas, resto));   // recursividad
        }
        return nodo;
    }

    static TreeSet<String> valores(List<String[]> filas, int col) {
        TreeSet<String> s = new TreeSet<>();
        for (String[] f : filas) s.add(f[col]);
        return s;
    }

    static void imprimir(Nodo n, String sangria) {
        if (n.hijos.isEmpty()) { System.out.println(" -> " + n.texto); return; }
        System.out.println(" [" + n.texto + "]");
        for (Map.Entry<String, Nodo> e : n.hijos.entrySet()) {
            System.out.print(sangria + "  |-- " + e.getKey());
            imprimir(e.getValue(), sangria + "  |   ");
        }
    }

    static String predecir(Nodo n, String[] columnas, String[] caso) {
        while (!n.hijos.isEmpty()) {
            int col = java.util.Arrays.asList(columnas).indexOf(n.texto);
            n = n.hijos.get(caso[col]);
        }
        return n.texto;
    }

    static void resolver(String titulo, String[] columnas, String[][] datos, String[] caso) {
        List<String[]> filas = new ArrayList<>(List.of(datos));
        List<Integer> atributos = new ArrayList<>();
        for (int i = 0; i < columnas.length - 1; i++) atributos.add(i);
        Nodo raiz = construir(filas, columnas, atributos);
        System.out.println("=== " + titulo + " ===");
        System.out.print("Arbol:");
        imprimir(raiz, "");
        System.out.println("Prediccion para " + String.join(", ", caso) + ": " + predecir(raiz, columnas, caso));
        System.out.println();
    }

    public static void main(String[] args) {
        resolver("Asistencia (sesion 7)", new String[]{"Temperatura", "Humedad", "Asiste"}, new String[][]{
            {"Alta", "Alta", "No"}, {"Alta", "Baja", "Si"}, {"Baja", "Alta", "Si"}, {"Baja", "Baja", "Si"},
            {"Alta", "Alta", "No"}, {"Baja", "Baja", "Si"}, {"Alta", "Baja", "Si"}, {"Baja", "Alta", "No"}
        }, new String[]{"Alta", "Alta"});

        resolver("Aprueba laboratorio (ejercicio propuesto)", new String[]{"Dificultad", "Preparacion", "Aprueba"}, new String[][]{
            {"Dificil", "Alta", "Si"}, {"Dificil", "Baja", "No"}, {"Facil", "Alta", "Si"}, {"Facil", "Baja", "Si"},
            {"Dificil", "Alta", "Si"}, {"Facil", "Baja", "No"}, {"Dificil", "Baja", "No"}, {"Facil", "Alta", "Si"}
        }, new String[]{"Facil", "Baja"});

        resolver("Jugar al aire libre (ejemplo Oracle 4-3)", new String[]{"Cielo", "Temperatura", "Humedad", "Viento", "Juega"}, new String[][]{
            {"Soleado", "Calor", "Alta", "Debil", "No"}, {"Soleado", "Calor", "Alta", "Fuerte", "No"},
            {"Nublado", "Calor", "Alta", "Debil", "Si"}, {"Lluvia", "Templado", "Alta", "Debil", "Si"},
            {"Lluvia", "Fresco", "Normal", "Debil", "Si"}, {"Lluvia", "Fresco", "Normal", "Fuerte", "No"},
            {"Nublado", "Fresco", "Normal", "Fuerte", "Si"}, {"Soleado", "Templado", "Alta", "Debil", "No"},
            {"Soleado", "Fresco", "Normal", "Debil", "Si"}, {"Lluvia", "Templado", "Normal", "Debil", "Si"},
            {"Soleado", "Templado", "Normal", "Fuerte", "Si"}, {"Nublado", "Templado", "Alta", "Fuerte", "Si"},
            {"Nublado", "Calor", "Normal", "Debil", "Si"}, {"Lluvia", "Templado", "Alta", "Fuerte", "No"}
        }, new String[]{"Soleado", "Fresco", "Normal", "Fuerte"});
    }
}
