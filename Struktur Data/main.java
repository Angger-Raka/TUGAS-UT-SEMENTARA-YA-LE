import java.util.Arrays;

/**
 * Program Java untuk Tugas Praktik Struktur Data.
 * Berisi implementasi Merge Sort dan Counting Sort untuk
 * mengurutkan data dari terbesar ke terkecil.
 */
public class TugasStrukturData {

    public static void main(String[] args) {
        // --- Soal 1: Merge Sort (Descending) ---
        System.out.println("--- 1. Merge Sort (Terbesar ke Terkecil) ---");
        // Tentukan 8 elemen data
        int[] dataMerge = {38, 27, 43, 3, 9, 82, 10, 55};
        
        System.out.println("Data Awal  : " + Arrays.toString(dataMerge));
        mergeSortDescending(dataMerge, dataMerge.length);
        System.out.println("Data Urut  : " + Arrays.toString(dataMerge));
        System.out.println();

        // --- Soal 2: Counting Sort (Descending) ---
        System.out.println("--- 2. Counting Sort (Terbesar ke Terkecil) ---");
        // Tentukan 8 elemen data (sebaiknya bilangan non-negatif)
        int[] dataCounting = {4, 2, 2, 8, 3, 3, 1, 10, 5, 8}; // > 8 elemen
        
        System.out.println("Data Awal  : " + Arrays.toString(dataCounting));
        countingSortDescending(dataCounting);
        System.out.println("Data Urut  : " + Arrays.toString(dataCounting));
        System.out.println();
    }

    // --- Implementasi 1: Merge Sort ---

    /**
     * Fungsi utama untuk Merge Sort (Descending).
     * @param arr Array yang akan diurutkan
     * @param n Ukuran array
     */
    public static void mergeSortDescending(int[] arr, int n) {
        // Base case: jika array punya 1 elemen, sudah terurut
        if (n < 2) {
            return;
        }
        
        // 1. Divide (Bagi)
        int mid = n / 2;
        int[] leftArray = new int[mid];
        int[] rightArray = new int[n - mid];

        // Salin data ke array kiri
        for (int i = 0; i < mid; i++) {
            leftArray[i] = arr[i];
        }
        // Salin data ke array kanan
        for (int i = mid; i < n; i++) {
            rightArray[i - mid] = arr[i];
        }

        // 2. Conquer (Taklukkan secara rekursif)
        mergeSortDescending(leftArray, mid);
        mergeSortDescending(rightArray, n - mid);

        // 3. Merge (Gabungkan)
        merge(arr, leftArray, rightArray, mid, n - mid);
    }

    /**
     * Fungsi untuk menggabungkan dua sub-array terurut (Descending).
     */
    private static void merge(int[] arr, int[] leftArr, int[] rightArr, int leftSize, int rightSize) {
        int i = 0; // Indeks untuk leftArr
        int j = 0; // Indeks untuk rightArr
        int k = 0; // Indeks untuk arr (array utama)

        // Bandingkan elemen dan masukkan yang LEBIH BESAR terlebih dahulu
        while (i < leftSize && j < rightSize) {
            // KUNCI PENGURUTAN DESCENDING ADA DI SINI: >=
            if (leftArr[i] >= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        // Salin sisa elemen jika ada
        while (i < leftSize) {
            arr[k++] = leftArr[i++];
        }
        while (j < rightSize) {
            arr[k++] = rightArr[j++];
        }
    }


    // --- Implementasi 2: Counting Sort ---

    /**
     * Fungsi utama untuk Counting Sort (Descending).
     * @param arr Array yang akan diurutkan (asumsi non-negatif)
     */
    public static void countingSortDescending(int[] arr) {
        if (arr.length == 0) {
            return;
        }

        // 1. Temukan elemen maksimum (k)
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        // 2. Buat count array (ukuran k + 1)
        // Indeks array ini mewakili nilai data
        int[] countArray = new int[max + 1];

        // 3. Hitung frekuensi setiap elemen
        for (int num : arr) {
            countArray[num]++;
        }

        // 4. Susun kembali array utama
        int arrIndex = 0; // Indeks untuk menimpa array asli (arr)

        // KUNCI PENGURUTAN DESCENDING:
        // Iterasi dari nilai terbesar (max) ke terkecil (0)
        for (int i = max; i >= 0; i--) {
            // Selama hitungan untuk angka 'i' masih ada
            while (countArray[i] > 0) {
                arr[arrIndex] = i;  // Masukkan angka 'i' ke array
                arrIndex++;         // Geser indeks array
                countArray[i]--;    // Kurangi hitungan
            }
        }
    }
}