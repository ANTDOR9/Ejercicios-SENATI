// S04 - Recursividad: los 7 ejemplos de la sesion + potencia (Oracle 3-2)
// Cada metodo tiene: caso base (se detiene) y paso recursivo (se llama a si mismo)
// Compilar: javac Recursividad.java   Ejecutar: java Recursividad
import java.util.HashMap;
import java.util.Map;

public class Recursividad {

    // 1. Sumatoria 1 + 2 + ... + n
    static int sumatoria(int n) {
        if (n == 0) return 0;              // caso base
        return n + sumatoria(n - 1);       // paso recursivo
    }

    // 2. Fibonacci optimizado con memoizacion (guarda resultados ya calculados)
    static Map<Integer, Long> memo = new HashMap<>();
    static long fibonacci(int n) {
        if (n <= 1) return n;              // F(0)=0, F(1)=1
        if (memo.containsKey(n)) return memo.get(n);
        long resultado = fibonacci(n - 1) + fibonacci(n - 2);
        memo.put(n, resultado);
        return resultado;
    }

    // 3. Invertir una cadena
    static String invertir(String s) {
        if (s.isEmpty()) return "";
        return invertir(s.substring(1)) + s.charAt(0);
    }

    // 4. Busqueda binaria (el arreglo debe estar ordenado)
    static int busquedaBinaria(int[] a, int buscado, int inicio, int fin) {
        if (inicio > fin) return -1;       // no esta
        int medio = (inicio + fin) / 2;
        if (a[medio] == buscado) return medio;
        if (buscado < a[medio]) return busquedaBinaria(a, buscado, inicio, medio - 1);
        return busquedaBinaria(a, buscado, medio + 1, fin);
    }

    // 5. Factorial (0! = 1). En el PDF de Oracle el caso base era n == 1 y falla con 0
    static long factorial(int n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    // 6. Contar digitos
    static int contarDigitos(int n) {
        n = Math.abs(n);
        if (n < 10) return 1;
        return 1 + contarDigitos(n / 10);
    }

    // 7. Suma de una lista (arreglo) desde una posicion
    static int sumaLista(int[] lista, int i) {
        if (i == lista.length) return 0;   // lista "vacia"
        return lista[i] + sumaLista(lista, i + 1);
    }

    // Extra Oracle 3-2: potencia a^n
    static int potencia(int a, int n) {
        if (n == 0) return 1;
        return a * potencia(a, n - 1);
    }

    public static void main(String[] args) {
        int[] ordenado = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        System.out.println("1. Sumatoria(5)          = " + sumatoria(5));
        System.out.println("2. Fibonacci(10)         = " + fibonacci(10) + "   Fibonacci(50) = " + fibonacci(50));
        System.out.println("3. Invertir(\"SENATI\")    = " + invertir("SENATI"));
        System.out.println("4. Buscar 23             = posicion " + busquedaBinaria(ordenado, 23, 0, ordenado.length - 1));
        System.out.println("   Buscar 7              = posicion " + busquedaBinaria(ordenado, 7, 0, ordenado.length - 1) + " (no existe)");
        System.out.println("5. Factorial(5)          = " + factorial(5) + "   Factorial(0) = " + factorial(0));
        System.out.println("6. Digitos de 2026       = " + contarDigitos(2026));
        System.out.println("7. Suma de {4, 8, 15}    = " + sumaLista(new int[]{4, 8, 15}, 0));
        System.out.println("8. Potencia 2^10         = " + potencia(2, 10));
    }
}
