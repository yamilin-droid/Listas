import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Crear arreglo
        int[] miArreglo = {1, 32, 4, 12, 32, 54, 36, 73};
        
        // Leer y mostrar el arreglo
        System.out.println("Elementos del arreglo:");
        for (int i = 0; i < miArreglo.length; i++) {
            System.out.print(miArreglo[i] + " ");
        }
        // O usando for-each
        // for (int num : miArreglo) {
        //     System.out.print(num + " ");
        // }
    }
}