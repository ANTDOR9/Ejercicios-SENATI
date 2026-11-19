// Nodo de un arbol binario (version corregida de la leccion Oracle 3-1)
public class Nodo {
    int dato;
    Nodo izquierdo;
    Nodo derecho;

    public Nodo(int dato) {
        this.dato = dato;
        izquierdo = null;
        derecho = null;
    }

    public void setIzquierdo(Nodo nodo) { izquierdo = nodo; }
    public void setDerecho(Nodo nodo) { derecho = nodo; }
    public Nodo getIzquierdo() { return izquierdo; }
    public Nodo getDerecho() { return derecho; }
    public int getDato() { return dato; }          // en el PDF decia "void getData()": debe devolver int
    public void setDato(int dato) { this.dato = dato; }
}
