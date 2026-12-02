package antdor;

import java.util.Map;
import java.util.HashMap;

public class Ejercicio6 {

	
	//MEMOIZACIÒN
	
	static Map<Integer, Integer> memoria= new HashMap<Integer, Integer>(); //diccionario
	
	
	static int sumarHasta (int n) {
		if (n==0) {
			return 0; //detener recursividad en una funcion (RETORNAMOS 0 PARA NO ALTERAR LA SUMA
		}
		//consultamos si la clave con el valor n, ya existe en la memoria
		//en caso existe; lo recuperamos
		if (memoria.containsKey(n)) {
			System.out.println("recuperando el valor ... " +n);
			return memoria.get(n);
			
		}
		
		int suma = n+sumarHasta(n-1);
		memoria.put(n,  suma); //alamcenamos los calculos en la memoria
		System.out.println("suma:  " + suma);
		return suma;
	}
	
	
    public static void main(String[] args) {
    	System.out.println("primera ejecucion" );
	    System.out.println(sumarHasta(5));
    	System.out.println("segunda ejecucion" );
	    System.out.println(sumarHasta(10));
	    
    	System.out.println("datos de la memoria" );
	    System.out.println(memoria);
	    
    }
}
