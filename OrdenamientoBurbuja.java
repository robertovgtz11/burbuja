import java.util.Scanner;

public class OrdenamientoBurbuja {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int cantidad;

        System.out.print("¿Cuantos numeros deseas ingresar? ");
        cantidad = teclado.nextInt();

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
        } else {
            // Crear el arreglo con el tamaño indicado por el usuario
            int[] numeros = new int[cantidad];

            // Leer los numeros y guardarlos en el arreglo
            for (int i = 0; i < cantidad; i++) {
                System.out.print("Ingresa el numero " + (i + 1) + ": ");
                numeros[i] = teclado.nextInt();
            }

            // Ordenamiento burbuja: de menor a mayor
            for (int i = 0; i < numeros.length - 1; i++) {
                for (int j = 0; j < numeros.length - 1 - i; j++) {
                    if (numeros[j] > numeros[j + 1]) {
                        int temporal = numeros[j];
                        numeros[j] = numeros[j + 1];
                        numeros[j + 1] = temporal;
                    }
                }
            }

            // Mostrar el arreglo ordenado
            System.out.println("\nNumeros ordenados de forma ascendente:");
            for (int i = 0; i < numeros.length; i++) {
                System.out.print(numeros[i] + " ");
            }
        }

        teclado.close();
    }
}
