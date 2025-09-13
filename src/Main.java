//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        int[] arr = new int[20];
        Random random = new Random();
        for (int i = 0; i < 20; i++) {
            arr[i] = random.nextInt(100) + 1;
        }


        int[] arrOrdenado = arr.clone();
        Arrays.sort(arrOrdenado);


        int numeroEnArreglo = arr[7];
        int numeroNoEnArreglo = 777;

        System.out.println("Arreglo: " + Arrays.toString(arr));
        System.out.println("Arreglo ordenado: " + Arrays.toString(arrOrdenado));
        System.out.println("\nBuscando: " + numeroEnArreglo + " (sí está) y " + numeroNoEnArreglo + " (no está)\n");


        System.out.println("=== BÚSQUEDA LINEAL ===");
        buscarLineal(arr, numeroEnArreglo);
        buscarLineal(arr, numeroNoEnArreglo);

        System.out.println();


        System.out.println("=== BÚSQUEDA BINARIA ===");
        buscarBinaria(arrOrdenado, numeroEnArreglo);
        buscarBinaria(arrOrdenado, numeroNoEnArreglo);
    }


    public static void buscarLineal(int[] arr, int valor) {
        int comparaciones = 0;
        for (int i = 0; i < arr.length; i++) {
            comparaciones++;
            if (arr[i] == valor) {
                System.out.println(valor + " encontrado en índice " + i + " | Comparaciones: " + comparaciones);
                return;
            }
        }
        System.out.println(valor + " no encontrado | Comparaciones: " + comparaciones);
    }


    public static void buscarBinaria(int[] arr, int valor) {
        int comparaciones = 0;
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {
            comparaciones++;
            int medio = (inicio + fin) / 2;

            if (arr[medio] == valor) {
                System.out.println(valor + " encontrado en índice " + medio + " | Comparaciones: " + comparaciones);
                return;
            }

            comparaciones++;
            if (arr[medio] < valor) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        System.out.println(valor + " no encontrado | Comparaciones: " + comparaciones);
    }
}