package antdor;


//Implementacion 1: Definir la estrucutra de nuestro arbol
public class Nodo {
	int valor;  //raiz
	Nodo izquierdo;
	Nodo derecho;

	//Implementacion de nuestro constructor
	public Nodo(int valor) {
		this.valor= valor;  //asignamos a nuestro valor de clase
		//Los nodos inicialmente seran nulos
		this.izquierdo=null;
		this.derecho=null;
		
	}
}
