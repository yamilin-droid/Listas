using System;

class Program {
    static void Main() {
        // Crear arreglo
        int[] miArreglo = {1, 32, 4, 12, 32, 54, 36, 73};
        
        // Leer y mostrar el arreglo
        Console.WriteLine("Elementos del arreglo:");
        foreach (int num in miArreglo) {
            Console.Write(num + " ");
        }
    }
}