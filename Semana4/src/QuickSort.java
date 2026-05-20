import java.util.Arrays;
import java.util.Random;


public class QuickSort {

    public static void main(String[] args) {
        QuickSort qs = new QuickSort();
        int tamano = 10;
        int[] datos = qs.generarArrayAleatorio(tamano);

        System.out.println("--- QuickSort: Caso Normal ---");
        System.out.println("Array original:  " + Arrays.toString(datos));

        qs.ordenar(datos, 0, datos.length - 1);

        System.out.println("Array ordenado:  " + Arrays.toString(datos));
    }


    public void ordenar(int[] arr, int bajo, int alto) {
        if (bajo < alto) {

            int indiceParticion = particion(arr, bajo, alto);


            ordenar(arr, bajo, indiceParticion);
            ordenar(arr, indiceParticion + 1, alto);
        }
    }


    private int particion(int[] arr, int bajo, int alto) {
        int pivote = arr[bajo + (alto - bajo) / 2];
        int i = bajo - 1;
        int j = alto + 1;

        while (true) {

            do {
                i++;
            } while (arr[i] < pivote);


            do {
                j--;
            } while (arr[j] > pivote);


            if (i >= j) {
                return j;
            }


            intercambiar(arr, i, j);
        }
    }

    private void intercambiar(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private int[] generarArrayAleatorio(int n) {
        Random rand = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(100);
        }
        return arr;
    }
}
