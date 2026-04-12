import java.util.Random;

public class PerformanceAnalyzer {

    static Product[] generateProducts(int size) {
        Random rand = new Random();
        Product[] arr = new Product[size];

        for (int i = 0; i < size; i++) {
            arr[i] = new Product(
                    "Product" + i,
                    "Category" + (i % 5),
                    rand.nextDouble() * 1000,
                    rand.nextInt(500),
                    rand.nextInt(10000)
            );
        }
        return arr;
    }

    static long measureInsertion(Product[] arr) {
        Product[] copy = arr.clone();

        long start = System.nanoTime();
        insertionSort(copy);
        long end = System.nanoTime();

        return (end - start);
    }

    static long measureMerge(Product[] arr) {
        Product[] copy = arr.clone();

        long start = System.nanoTime();
        mergeSort(copy, 0, copy.length - 1);
        long end = System.nanoTime();

        return (end - start);
    }

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 5000, 10000};

        System.out.println("Size | Insertion(ns) | Merge(ns)");

        for (int size : sizes) {
            Product[] arr = generateProducts(size);

            long t1 = measureInsertion(arr);
            long t2 = measureMerge(arr);

            System.out.println(size + " | " + t1 + " | " + t2);
        }
    }

    // INSERTION SORT (right to left)
    static void insertionSort(Product[] arr) {
        for (int i = arr.length - 2; i >= 0; i--) {
            Product key = arr[i];
            int j = i + 1;

            while (j < arr.length && arr[j].compareTo(key) < 0) {
                arr[j - 1] = arr[j];
                j++;
            }
            arr[j - 1] = key;
        }
    }

    // MERGE SORT
    static void mergeSort(Product[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(Product[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Product[] L = new Product[n1];
        Product[] R = new Product[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];

        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i].salesCount >= R[j].salesCount) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1)
            arr[k++] = L[i++];

        while (j < n2)
            arr[k++] = R[j++];
    }
}