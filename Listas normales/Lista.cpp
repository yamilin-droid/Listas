#include <iostream>
#include <vector>

int main() {
    // Crear vector
    std::vector<int> miVector = {1, 32, 4, 12, 32, 54, 36, 73};
    
    // Leer y mostrar el vector
    std::cout << "Elementos del vector: ";
    for (int i = 0; i < miVector.size(); i++) {
        std::cout << miVector[i] << " ";
    }
    // O usando range-based for loop (C++11 o superior)
    // for (int num : miVector) {
    //     std::cout << num << " ";
    // }
    
    return 0;
}