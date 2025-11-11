class Nodo {
    int dato;
    Nodo siguiente;
    
    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

public class Main {
    public static void main(String[] args) {
        // Crear nodos
        Nodo nodo1 = new Nodo(1);
        Nodo nodo2 = new Nodo(32);
        Nodo nodo3 = new Nodo(4);
        // ... y así con los demás nodos
        
        // Enlazar nodos
        nodo1.siguiente = nodo2;
        nodo2.siguiente = nodo3;
        // ... y así con los demás nodos
        
        // Recorrer la lista
        System.out.println("Elementos de la lista enlazada:");
        Nodo actual = nodo1;
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }
    }
}