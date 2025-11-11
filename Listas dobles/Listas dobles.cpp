#include <iostream>

struct Nodo {
    int dato;
    Nodo* siguiente;
    Nodo* anterior;
    
    Nodo(int valor) : dato(valor), siguiente(nullptr), anterior(nullptr) {}
};

int main() {
    // Crear nodos
    Nodo* nodo1 = new Nodo(1);
    Nodo* nodo2 = new Nodo(32);
    Nodo* nodo3 = new Nodo(4);
    // ... crear más nodos

    // Enlazar nodos (ida)
    nodo1->siguiente = nodo2;
    nodo2->siguiente = nodo3;
    // ... enlazar más nodos

    // Enlazar nodos (vuelta)
    nodo3->anterior = nodo2;
    nodo2->anterior = nodo1;
    // ... enlazar más nodos

    // Recorrer hacia adelante
    std::cout << "Recorrido hacia adelante: ";
    Nodo* actual = nodo1;
    while (actual != nullptr) {
        std::cout << actual->dato << " ";
        actual = actual->siguiente;
    }

    // Recorrer hacia atrás
    std::cout << "\nRecorrido hacia atrás: ";
    actual = nodo3; // Último nodo
    while (actual != nullptr) {
        std::cout << actual->dato << " ";
        actual = actual->anterior;
    }

    // Liberar memoria
    delete nodo3;
    delete nodo2;
    delete nodo1;
    
    return 0;
}