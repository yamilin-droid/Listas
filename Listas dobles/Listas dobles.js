class Nodo {
    constructor(dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }
}

// Crear nodos
const nodo1 = new Nodo(1);
const nodo2 = new Nodo(32);
const nodo3 = new Nodo(4);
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
console.log("Recorrido hacia adelante:");
let actual = nodo1;
while (actual !== null) {
    process.stdout.write(actual.dato + " ");
    actual = actual.siguiente;
}

// Recorrer hacia atrás
console.log("\nRecorrido hacia atrás:");
actual = nodo3; // Último nodo
while (actual !== null) {
    process.stdout.write(actual.dato + " ");
    actual = actual.anterior;
}