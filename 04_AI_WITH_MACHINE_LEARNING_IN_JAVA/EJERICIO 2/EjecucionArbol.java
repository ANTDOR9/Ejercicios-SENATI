package antdor;

public class EjecucionArbol {
	public static void main(String [] args) {
		int[] valores = {50, 30,70,20,40,60,80};
		ArbolBinario arbol=new ArbolBinario();
		for (int i: valores) {
			arbol.insertar(i);
		}

					
		System.out.println("pre order");
		arbol.preOrder(arbol.raiz);
		//llamar a tus metodos restantes
		System.out.println("in order: ");
		arbol.inOrder(arbol.raiz);
		System.out.println("post order:  ");
		arbol.postOrder(arbol.raiz);
	}

}
