package dataStructure;
import java.util.Arrays;

public class BubbleSort {
    public int[] bubbleSort(int[] arr, int iterations) {
        if (arr == null || arr.length == 0) {
            return arr; 
        }   

        //jika jumlah iterasi kurang dari atau sama dengan 0, tidak ada perubahan

        if (iterations <= 0) {
            return arr; 
        }

        int n = arr.length;
        int iterCount = 0;

        //proses bubble sort dengan batasan iterasi
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    //tukar elemen
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            iterCount++;

            //jika tidak ada pertukaran atau sudah mencapai batas iterasi, hentikan proses
            if (iterCount == iterations) {
                break; 
            }
            
            //jika tidak ada pertukaran, array sudah terurut
            if (!swapped) {
                break;
        }
    }
    
        return arr; 
    }
}
