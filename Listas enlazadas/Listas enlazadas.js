// Clase Nodo
class Nodo {
    constructor(dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}

// Crear nodos
const nodo1 = new Nodo(1);
const nodo2 = new Nodo(32);
const nodo3 = new Nodo(4);
// ... y así con los demás nodos

// Enlazar nodos
nodo1.siguiente = nodo2;
nodo2.siguiente = nodo3;
// ... y así con los demás nodos

// Recorrer la lista
console.log("Elementos de la lista enlazada:");
let actual = nodo1;
while (actual !== null) {
    process.stdout.write(actual.dato + " ");
    actual = actual.siguiente;
}