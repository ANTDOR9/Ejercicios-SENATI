// S01 - Datos e informacion: clasificar datos segun su naturaleza
// Compilar: javac TiposDeDatos.java   Ejecutar: java TiposDeDatos
public class TiposDeDatos {

    // Clasifica un dato con reglas sencillas
    static String clasificar(String nombre, String valor, boolean tieneOrden) {
        boolean esNumero = valor.matches("-?\\d+(\\.\\d+)?");
        if (!esNumero) {
            return tieneOrden ? "Cualitativo ordinal" : "Cualitativo nominal";
        }
        return valor.contains(".") ? "Cuantitativo continuo" : "Cuantitativo discreto";
    }

    public static void main(String[] args) {
        // {nombre, valor, tiene orden?}
        String[][] datos = {
            {"color", "rojo", "no"},
            {"talla", "mediana", "si"},
            {"numero de hijos", "2", "no"},
            {"peso (kg)", "68.5", "no"},
            {"nivel de ingles", "intermedio", "si"},
            {"edad", "23", "no"}
        };

        System.out.println("DATO               VALOR        TIPO");
        for (String[] d : datos) {
            String tipo = clasificar(d[0], d[1], d[2].equals("si"));
            System.out.printf("%-18s %-12s %s%n", d[0], d[1], tipo);
        }

        // Datos vs informacion: los datos sueltos no dicen nada,
        // al darles contexto se vuelven informacion.
        String hora = "10:30";
        int temperatura = 23;
        String semaforo = "rojo";
        System.out.println();
        System.out.println("Datos sueltos: " + hora + ", " + temperatura + ", " + semaforo);
        System.out.println("Informacion:   A las " + hora + " la temperatura fue de " + temperatura
                + " grados y el semaforo estaba en " + semaforo + ".");
    }
}
