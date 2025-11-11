using System;

class Nodo {
    public int dato;
    public Nodo siguiente;
    public Nodo anterior;
    
    public Nodo(int valor) {
        dato = valor;
        siguiente = null;
        anterior = null;
    }
}

class Program {
    static void Main() {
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
        Console.WriteLine("Recorrido hacia adelante:");
        Nodo actual = nodo1;
        while (actual != null) {
            Console.Write(actual.dato + " ");
            actual = actual.siguiente;
        }

        // Recorrer hacia atrás
        Console.WriteLine("\nRecorrido hacia atrás:");
        actual = nodo3; // Último nodo
        while (actual != null) {
            Console.Write(actual.dato + " ");
            actual = actual.anterior;
        }
    }
}