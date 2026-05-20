import java.util.Arrays;


public class MergeSort {

    public void ordenar(int[] arr) {
        if (arr == null || arr.length < 2) return;
        mergeSort(arr);
    }

    private void mergeSort(int[] arr) {
        if (arr.length < 2) return;
        int medio = arr.length / 2;
        int[] izq = Arrays.copyOfRange(arr, 0, medio);
        int[] der = Arrays.copyOfRange(arr, medio, arr.length);

        mergeSort(izq);
        mergeSort(der);
        merge(arr, izq, der);
    }

    private void merge(int[] arr, int[] izq, int[] der) {
        int i = 0, j = 0, k = 0;
        while (i < izq.length && j < der.length) {
            if (izq[i] <= der[j]) {
                arr[k++] = izq[i++];
            } else {
                arr[k++] = der[j++];
            }
        }
        while (i < izq.length) arr[k++] = izq[i++];
        while (j < der.length) arr[k++] = der[j++];
    }
}
