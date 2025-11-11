public class Main {
    static class Nodo {
        int dato;
        Nodo siguiente;
        Nodo anterior;
        
        public Nodo(int dato) {
            this.dato = dato;
        }
    }

    public static void main(String[] args) {
        // Crear nodos
        Nodo[] nodos = new Nodo[8];
        int[] valores = {1, 32, 4, 12, 32, 54, 36, 73};
        
        for (int i = 0; i < valores.length; i++) {
            nodos[i] = new Nodo(valores[i]);
        }

        // Enlazar nodos
        for (int i = 0; i < nodos.length; i++) {
            if (i > 0) {
                nodos[i].anterior = nodos[i-1];
            }
            if (i < nodos.length - 1) {
                nodos[i].siguiente = nodos[i+1];
            }
        }

        // Recorrer hacia adelante
        System.out.println("Recorrido hacia adelante:");
        Nodo actual = nodos[0];
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.siguiente;
        }

        // Recorrer hacia atrás
        System.out.println("\nRecorrido hacia atrás:");
        actual = nodos[nodos.length - 1];
        while (actual != null) {
            System.out.print(actual.dato + " ");
            actual = actual.anterior;
        }
    }
}