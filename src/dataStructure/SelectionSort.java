package dataStructure;
import java.util.Arrays;

public class SelectionSort {
    public int[] selectionSort(int[] arr, int iterations) {
        if (arr == null || arr.length == 0) {
            return arr; 
        }   

        //jika jumlah iterasi kurang dari atau sama dengan 0, tidak ada perubahan
        if (iterations <= 0) {
            return arr; 
        }

        int n = arr.length;

        //proses selection sort dengan batasan iterasi
        for (int i = 0; i < n - 1 && i < iterations; i++) {
            int minIndex = i; // indeks elemen terkecil
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            //tukar elemen terkecil dengan elemen pertama dari bagian yang belum terurut
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }

        return arr;
    }
}