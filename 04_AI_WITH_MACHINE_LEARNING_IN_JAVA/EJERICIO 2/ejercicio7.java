package antdor;

public class ejercicio7 {
	
	//flujo recurisvo ascendente
	//i ---> para controlar los indices del arrays
	//valores -->nuestro array
	
	static void verArray(int i, int [] valores) {
		if (i==valores.length) { //->si nuestro inidice llega a la longitud del array
			return;   //detenemos la recursividad
		}
		
		verArray(i+1, valores);   //llamada recursiva reduciendo el problema (ASC)
		System.out.println(valores [i]);   //mostramos en consola los valores del array (desapilando)
		}
	
		public static void main(string [] args) {
			verArray(0, new int[] {10,12,15,16,20});
		}

}