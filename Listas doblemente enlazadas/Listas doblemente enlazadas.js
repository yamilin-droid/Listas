class Nodo {
    constructor(dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }
}

// Crear nodos
const valores = [1, 32, 4, 12, 32, 54, 36, 73];
const nodos = valores.map(valor => new Nodo(valor));

// Enlazar nodos
for (let i = 0; i < nodos.length; i++) {
    if (i > 0) {
        nodos[i].anterior = nodos[i-1];
    }
    if (i < nodos.length - 1) {
        nodos[i].siguiente = nodos[i+1];
    }
}

// Recorrer hacia adelante
console.log("Recorrido hacia adelante:");
let actual = nodos[0];
while (actual !== null) {
    process.stdout.write(actual.dato + " ");
    actual = actual.siguiente;
}

// Recorrer hacia atrás
console.log("\nRecorrido hacia atrás:");
actual = nodos[nodos.length - 1];
while (actual !== null) {
    process.stdout.write(actual.dato + " ");
    actual = actual.anterior;
}