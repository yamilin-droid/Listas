using System;

class Nodo {
    public int dato;
    public Nodo siguiente;
    public Nodo anterior;
    
    public Nodo(int valor) {
        dato = valor;
    }
}

class Program {
    static void Main() {
        // Crear nodos
        int[] valores = {1, 32, 4, 12, 32, 54, 36, 73};
        Nodo[] nodos = new Nodo[valores.Length];
        
        for (int i = 0; i < valores.Length; i++) {
            nodos[i] = new Nodo(valores[i]);
        }

        // Enlazar nodos
        for (int i = 0; i < nodos.Length; i++) {
            if (i > 0) {
                nodos[i].anterior = nodos[i-1];
            }
            if (i < nodos.Length - 1) {
                nodos[i].siguiente = nodos[i+1];
            }
        }

        // Recorrer hacia adelante
        Console.WriteLine("Recorrido hacia adelante:");
        Nodo actual = nodos[0];
        while (actual != null) {
            Console.Write(actual.dato + " ");
            actual = actual.siguiente;
        }

        // Recorrer hacia atrás
        Console.WriteLine("\nRecorrido hacia atrás:");
        actual = nodos[nodos.Length - 1];
        while (actual != null) {
            Console.Write(actual.dato + " ");
            actual = actual.anterior;
        }
    }
}