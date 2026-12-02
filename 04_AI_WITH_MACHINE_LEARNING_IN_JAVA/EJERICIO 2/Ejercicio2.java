package antdor;

public class Ejercicio2 {
	//PROCEDIMIENTO RECURSIVO
    static void decrementar(int n) {
        //1. Condición Base: Sirve para detener la llamada recursiva
        if (n==0) {
            return;
        }
        System.out.println("APILANDO");
        System.out.println(n);// → Muestra el valor de n mientras se apila en el STACK
        //llamada recursiva: Sirve para reducir el problema
        decrementar(n-1);
        System.out.println("SE CUMPLIO CON EL CASO BASE");
        System.out.println("DESAPILANDO");
        System.out.println(n);// → Muestra el valor de n mientras se desapila en el STACK
    }

    public static void main(String[] args) {
        decrementar(5);
    }
}



