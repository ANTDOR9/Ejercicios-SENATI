package antdor;

public class Ejercicio3 {
  //sumarhasta : funcion d(de retorno) recursiva

	static int factorialHasta (int n) {
		if (n==0) {
			return 0; //detener recursividad en una funcion (RETORNAMOS 0 PARA NO ALTERAR LA SUMA
		}
		int suma = n+factorialHasta(n-1);
		System.out.println("suma:  " + suma);
		return suma;
	}

	
	
	
	
	
	static String linealHasta(int e) {
	    if (e == 0) {
	        return ""; // texto vacío para detener la recursividad
	    }
	    String linea = linealHasta(e - 1) + e + " ";
	    System.out.println("lineal:  " + linea);
	    return linea;
	}

	

	
	

    
    
    
    static int recursiva2 (int p) {
    	if (p == 0) {
    		return 0;
    	}
    int sumando = p+recursiva2(p-1);
    System.out.println("operaciones:  " + sumando);
    return sumando;
}
    
    
    
    
    public static void main(String[] args) {
    	    System.out.println(factorialHasta(5));
    	    System.out.println(linealHasta(5));

    	    System.out.println(recursiva2(5));
    	}
    }
    
    
  

