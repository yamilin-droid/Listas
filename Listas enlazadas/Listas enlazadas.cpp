#include <iostream>

struct Nodo {
    int dato;
    Nodo* siguiente;
    
    Nodo(int valor) : dato(valor), siguiente(nullptr) {}
};

int main() {
    // Crear nodos
    Nodo* nodo1 = new Nodo(1);
    Nodo* nodo2 = new Nodo(32);
    Nodo* nodo3 = new Nodo(4);
    // ... y así con los demás nodos
    
    // Enlazar nodos
    nodo1->siguiente = nodo2;
    nodo2->siguiente = nodo3;
    // ... y así con los demás nodos
    
    // Recorrer la lista
    std::cout << "Elementos de la lista enlazada: ";
    Nodo* actual = nodo1;
    while (actual != nullptr) {
        std::cout << actual->dato << " ";
        actual = actual->siguiente;
    }
    
    // Liberar memoria (importante en C++)
    delete nodo3;
    delete nodo2;
    delete nodo1;
    
    return 0;
}