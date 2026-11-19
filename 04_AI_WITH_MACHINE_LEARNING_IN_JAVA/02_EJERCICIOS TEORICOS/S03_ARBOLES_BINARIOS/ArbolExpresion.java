// S03 - Ejercicios 17 al 28: arboles de expresiones algebraicas
// Los operadores van en los nodos internos y las letras en las hojas.
// Compilar: javac ArbolExpresion.java   Ejecutar: java ArbolExpresion
public class ArbolExpresion {

    static class NodoE {
        String valor;
        NodoE izq, der;
        NodoE(String valor, NodoE izq, NodoE der) { this.valor = valor; this.izq = izq; this.der = der; }
    }

    // Lector muy simple que respeta parentesis y prioridad (* / antes que + -)
    static String texto;
    static int pos;

    static NodoE leer(String expresion) {
        texto = expresion.replace(" ", "");
        pos = 0;
        return sumaResta();
    }
    static NodoE sumaResta() {
        NodoE nodo = multDiv();
        while (pos < texto.length() && (texto.charAt(pos) == '+' || texto.charAt(pos) == '-')) {
            String op = String.valueOf(texto.charAt(pos++));
            nodo = new NodoE(op, nodo, multDiv());
        }
        return nodo;
    }
    static NodoE multDiv() {
        NodoE nodo = factor();
        while (pos < texto.length() && (texto.charAt(pos) == '*' || texto.charAt(pos) == '/')) {
            String op = String.valueOf(texto.charAt(pos++));
            nodo = new NodoE(op, nodo, factor());
        }
        return nodo;
    }
    static NodoE factor() {
        if (texto.charAt(pos) == '(') {
            pos++;                       // salta '('
            NodoE nodo = sumaResta();
            pos++;                       // salta ')'
            return nodo;
        }
        return new NodoE(String.valueOf(texto.charAt(pos++)), null, null);
    }

    static void imprimir(NodoE n, String sangria) {
        if (n == null) return;
        imprimir(n.der, sangria + "     ");
        System.out.println(sangria + "|-- " + n.valor);
        imprimir(n.izq, sangria + "     ");
    }
    static String preorden(NodoE n) { return n == null ? "" : n.valor + " " + preorden(n.izq) + preorden(n.der); }
    static String postorden(NodoE n) { return n == null ? "" : postorden(n.izq) + postorden(n.der) + n.valor + " "; }

    public static void main(String[] args) {
        String[] expresiones = {
            "A + B", "(A + B) * C", "A + (B * C)", "(A + B) * (C - D)",
            "((A + B) - C) / D", "(A * B) + ((C - D) / E)", "((A + B) * C) - ((D / E) + F)", "(A / B) + (C * (D - E))",
            "(((A + B) - C) * (D + E)) / F", "((A * B) + (C / D)) - ((E + F) * G)",
            "((A + (B * C)) - ((D / E) + F)) * G", "(((A - B) + (C * D)) / E) + (F - G)"
        };
        for (int i = 0; i < expresiones.length; i++) {
            NodoE raiz = leer(expresiones[i]);
            System.out.println("=== Ejercicio " + (i + 17) + ": " + expresiones[i] + " ===");
            imprimir(raiz, "");
            System.out.println("Prefija (preorden):  " + preorden(raiz).trim());
            System.out.println("Postfija (postorden): " + postorden(raiz).trim());
            System.out.println();
        }
    }
}
