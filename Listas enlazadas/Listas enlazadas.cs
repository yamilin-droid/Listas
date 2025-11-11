using System;

class Nodo {
    public int dato;
    public Nodo siguiente;
    
    public Nodo(int valor) {
        dato = valor;
        siguiente = null;
    }
}

class Program {
    static void Main() {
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
        Console.WriteLine("Elementos de la lista enlazada:");
        Nodo actual = nodo1;
        while (actual != null) {
            Console.Write(actual.dato + " ");
            actual = actual.siguiente;
        }
    }
}