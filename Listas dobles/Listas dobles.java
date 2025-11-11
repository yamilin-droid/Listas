class Nodo {
    int dato;
    Nodo siguiente;
    Nodo anterior;
    
    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }
}

public class Main {
    public static void main(String[] args) {
        // Crear nodos
        Nodo nodo1 = new Nodo(1);
        Nodo nodo2 = new Nodo(32);
        Nodo nodo3 = new Nodo(4);
        // ... crear más nodos

        // Enlazar nodos (ida)
        nodo1.siguiente = nodo2;
        nodo2.siguiente = nodo3;
        // ... enlazar más nodos

        // Enlazar nodos (vuelta)
        nodo3.anterior = nodo2;
        nodo2.anterior = nodo1;
        // ... enlazar más nodos

        // Recorrer hacia adelante
        System.out.println("Recorrido hacia adelante:");
        Nodo actual = nodo1;
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }

        // Recorrer hacia atrás
        System.out.println("\nRecorrido hacia atrás:");
        actual = nodo3; // Último nodo
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.anterior;
        }
    }
}