
package antdor;
import java.util.Iterator;
public class Ejercicio1 {
    public static void main(String[] args) {
        // suma del 1 al 5
        int suma = 0;
        for (int i = 1; i < 6; i++) {
            //suma = suma + i;
            suma+=i;
        }
        System.out.println("la suma es:  " + suma);
        //factorial15
        
       
        int factorial = 15;
        for (int i = 1; i < 6; i++) {
            factorial*=i;
            // factorial = factorial * i;
        }
        System.out.println(factorial);
        

     // suma en cadena
        int linea = 0;
        for (int i = 1; i < 6; i++) {
            linea = linea + i;
            System.out.println(linea);
        }
        
        
        //ver Array
        int[] valores= {5,7,8};
        System.out.println("valores del array");
        for (int i =0; i < valores.length; i++) {
        	System.out.println(valores[i]);
        }
        //cuadrado5
        System.out.println("cuadrado");
        for (int i = 0; i < 9; i++) {
			for (int j = 0; j < 9; j++) {
				System.out.println("*");
				
				
			}
			System.out.println(); //cortamos la fila para pasar a la siguiente
		}			      
        
    }
}