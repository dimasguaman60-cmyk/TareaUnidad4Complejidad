package unidad4;

import java.util.Random;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // ------------------ 1. CREAR MATRIZ 1000x1000 ------------------
        int filas = 1000;
        int columnas = 1000;

        int[][] matriz = new int[filas][columnas];
        Random rand = new Random();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = rand.nextInt(2001) - 1000;
            }
        }

        System.out.println("Matriz 1000x1000 generada correctamente.");

        // ------------------ 2. BÚSQUEDA SECUENCIAL ------------------
        int x = 50;

        long iniBus = System.nanoTime();
        boolean encontrado = busquedaSecuencial(matriz, x);
        long finBus = System.nanoTime();

        System.out.println("Busqueda secuencial: " + encontrado);
        System.out.println("Tiempo (ns): " + (finBus - iniBus));

        // ------------------ APLANAR MATRIZ ------------------
        int[] base = aplanarMatriz(matriz);

        // ------------------ BUBBLE SORT ------------------
        int[] bubble = Arrays.copyOf(base, base.length);
        medir("Bubble Sort", () -> bubbleSort(bubble));

        // ------------------ INSERTION SORT ------------------
        int[] insertion = Arrays.copyOf(base, base.length);
        medir("Insertion Sort", () -> insertionSort(insertion));

        // ------------------ MERGE SORT ------------------
        int[] merge = Arrays.copyOf(base, base.length);
        medir("Merge Sort", () -> mergeSort(merge, 0, merge.length - 1));

        // ------------------ SHELL SORT ------------------
        int[] shell = Arrays.copyOf(base, base.length);
        medir("Shell Sort", () -> shellSort(shell));

        // ------------------ COUNTING SORT ------------------
        int[] counting = Arrays.copyOf(base, base.length);
        medir("Counting Sort", () -> countingSort(counting));

        // ------------------ RADIX SORT ------------------
        int[] radix = Arrays.copyOf(base, base.length);
        medir("Radix Sort", () -> radixSort(radix));
    }

    // ================= MÉTODOS =================

    // Búsqueda secuencial
    public static boolean busquedaSecuencial(int[][] matriz, int x) {
        for (int[] fila : matriz) {
            for (int v : fila) {
                if (v == x || v == -x) return true;
            }
        }
        return false;
    }

    // Aplanar matriz
    public static int[] aplanarMatriz(int[][] matriz) {
        int[] arr = new int[matriz.length * matriz[0].length];
        int k = 0;
        for (int[] fila : matriz) {
            for (int v : fila) arr[k++] = v;
        }
        return arr;
    }

    // Medir tiempo
    public static void medir(String nombre, Runnable metodo) {
        long ini = System.nanoTime();
        metodo.run();
        long fin = System.nanoTime();
        System.out.println(nombre + " -> Tiempo (ns): " + (fin - ini));
    }

    // Bubble Sort
    public static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++)
            for (int j = 0; j < a.length - i - 1; j++)
                if (a[j] > a[j + 1]) {
                    int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t;
                }
    }

    // Insertion Sort
    public static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i], j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    // Merge Sort
    public static void mergeSort(int[] a, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(a, l, m);
            mergeSort(a, m + 1, r);
            merge(a, l, m, r);
        }
    }

    private static void merge(int[] a, int l, int m, int r) {
        int[] L = Arrays.copyOfRange(a, l, m + 1);
        int[] R = Arrays.copyOfRange(a, m + 1, r + 1);
        int i = 0, j = 0, k = l;
        while (i < L.length && j < R.length)
            a[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        while (i < L.length) a[k++] = L[i++];
        while (j < R.length) a[k++] = R[j++];
    }

    // Shell Sort
    public static void shellSort(int[] a) {
        for (int gap = a.length / 2; gap > 0; gap /= 2)
            for (int i = gap; i < a.length; i++) {
                int temp = a[i], j;
                for (j = i; j >= gap && a[j - gap] > temp; j -= gap)
                    a[j] = a[j - gap];
                a[j] = temp;
            }
    }

    // Counting Sort (adaptado a negativos)
    public static void countingSort(int[] a) {
        int min = Arrays.stream(a).min().getAsInt();
        int max = Arrays.stream(a).max().getAsInt();
        int[] count = new int[max - min + 1];
        for (int v : a) count[v - min]++;
        int k = 0;
        for (int i = 0; i < count.length; i++)
            while (count[i]-- > 0) a[k++] = i + min;
    }

    // Radix Sort (para enteros con signo)
    public static void radixSort(int[] a) {
        int max = Arrays.stream(a).map(Math::abs).max().getAsInt();
        for (int exp = 1; max / exp > 0; exp *= 10)
            countingRadix(a, exp);
    }

    private static void countingRadix(int[] a, int exp) {
        int[] out = new int[a.length];
        int[] count = new int[19]; // -9 a 9
        for (int v : a) count[(v / exp) % 10 + 9]++;
        for (int i = 1; i < count.length; i++) count[i] += count[i - 1];
        for (int i = a.length - 1; i >= 0; i--) {
            int idx = (a[i] / exp) % 10 + 9;
            out[--count[idx]] = a[i];
        }
        System.arraycopy(out, 0, a, 0, a.length);
    }
}
