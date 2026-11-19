// S06 - Juego Si/No con un arbol de decision (ejemplo de animales de la sesion)
// Cada nodo es una pregunta; las hojas son las respuestas.
// Compilar: javac JuegoSiNo.java   Ejecutar: java JuegoSiNo
import java.util.Scanner;

public class JuegoSiNo {

    static class Nodo {
        String texto;
        Nodo si, no;
        Nodo(String texto) { this.texto = texto; }                       // hoja (respuesta)
        Nodo(String texto, Nodo si, Nodo no) { this.texto = texto; this.si = si; this.no = no; }
        boolean esHoja() { return si == null && no == null; }
    }

    static Nodo crearArbol() {
        Nodo p4 = new Nodo("Vive en la selva?", new Nodo("un tigre"), new Nodo("un perro"));
        Nodo p5 = new Nodo("Es un reptil?", new Nodo("una serpiente"), new Nodo("un pez"));
        Nodo p6 = new Nodo("Puede volar?", new Nodo("un aguila"), new Nodo("un pinguino"));
        Nodo p7 = new Nodo("Es un insecto?", new Nodo("una mariposa"), new Nodo("un elefante marino"));
        Nodo p2 = new Nodo("Es un mamifero?", p4, p5);
        Nodo p3 = new Nodo("Es un ave?", p6, p7);
        return new Nodo("Es un animal terrestre?", p2, p3);
    }

    // Recorre el arbol segun las respuestas hasta llegar a una hoja
    static String jugar(Nodo actual, Scanner sc) {
        while (!actual.esHoja()) {
            System.out.print(actual.texto + " (si/no): ");
            String r = sc.nextLine().trim().toLowerCase();
            if (r.equals("si") || r.equals("s")) actual = actual.si;
            else if (r.equals("no") || r.equals("n")) actual = actual.no;
            else System.out.println("Responde solo si o no.");
        }
        return actual.texto;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Piensa en un animal y responde.");
        System.out.println("Es " + jugar(crearArbol(), sc) + "!");
    }
}
