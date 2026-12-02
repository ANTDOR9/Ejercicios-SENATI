package antdor;
  //Implementacion 2: Implementar el comportamiento del arbol binario
public class ArbolBinario {
	Nodo raiz;
	
	public ArbolBinario () {
		raiz= null; //inicuiamos nuestra raiz como nula
	}
	
	public Nodo insertarRec(Nodo raiz, int valor) {
		if (raiz==null) {
			raiz=new Nodo (valor);
			return raiz;
			
		}
		
		if (valor < raiz.valor) {
			raiz.izquierdo= insertarRec(raiz.izquierdo, valor);
		}
		else if (valor > raiz.valor) {
			raiz.derecho=insertarRec(raiz.derecho, valor);
		}
		return raiz;
	}
	
	public void insertar(int valor) {
		raiz=insertarRec(raiz, valor);
	}
	
	public void preOrder (Nodo nodo) {
		if (nodo!=null) {
			System.out.println(nodo.valor);
			preOrder(nodo.izquierdo);
			preOrder(nodo.derecho);
			
	    }
	}	

	public void inOrder(Nodo nodo) {
		if (nodo != null) {
			 inOrder(nodo.izquierdo);
			 System.out.println(nodo.valor);
			 inOrder(nodo.derecho);
			    }
			}

	public void postOrder(Nodo nodo) {
		if (nodo != null) {
			 postOrder(nodo.izquierdo);
			 postOrder(nodo.derecho);
			 System.out.println(nodo.valor);
			    
			
	}
	//50,30,70,20,40,60,80
}
}
