package antdor;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

public class Ejercicio8 {
	
	//MEMORIZACION
	static Map<Integer, Integer> memoria= new HashMap<Integer, Integer>(); //diccionario
	static Map<Integer, Integer> memorialinea= new HashMap<Integer, Integer>(); //diccionario


	static int sumarArray(int i, int[] valores) {
			if(i==valores.length) {
				return 0;
				
			}
			
			int suma = valores[i] +sumarArray (i+1, valores);
			return suma;
			
	}
	
	public static void main(String[] args)  {
		
	    System.out.println(sumarArray(0, new int[] {1,2,3,4,5}));
	    JOptionPane.showMessageDialog(null, sumarArray(0, new int [] {1,2,3,4,5}));
	}
	
	
	
	
}
