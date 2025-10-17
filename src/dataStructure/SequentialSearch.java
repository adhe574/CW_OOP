package dataStructure;

public class SequentialSearch {
    public int[] sequentialSearch(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return new int[] {-1, 0}; // array kosong atau null
        }

        int iterations = 0; // menghitung jumlah perbandingan

        for (int i = 0; i < arr.length; i++) {
            iterations++;
            if (arr[i] == target) {
                return new int[] {i, iterations}; // target ditemukan, jumlah iterasi = i+1
            }
        }

        return new int[] {-1, iterations}; // target tidak ditemukan
    }
}
