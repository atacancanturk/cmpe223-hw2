
//
// Title: HybridSorter class
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718 - 33943494414
// Section: 03
// Assignment: 2
// Description: This class implements a hybrid sorting algorithm that combines
//              Merge Sort and Insertion Sort. Merge Sort is used for large subarrays,
//              while Insertion Sort is used for small subarrays.
//
public class hybridSorter {

    private static final int THRESHOLD = 20;

    //
    // Summary: Sorts the entire array using the hybrid algorithm.
    // Precondition: arr is not null
    // Postcondition: arr is sorted in ascending order
    //
    public static void hybridSort(int[] arr) {
        sort(arr, 0, arr.length - 1);
    }

    //
    // Summary: Recursively sorts subarrays using Merge Sort and switches to
    //          Insertion Sort for small subarrays.
    // Precondition: left and right are valid indices
    // Postcondition: The subarray arr[left..right] is sorted
    //
    private static void sort(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        if (right - left + 1 <= THRESHOLD) {
            insertionSort(arr, left, right);
            return;
        }

        int mid = (left + right) / 2;
        sort(arr, left, mid);
        sort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    //
    // Summary: Sorts a subarray using Insertion Sort.
    // Precondition: left and right are valid indices
    // Postcondition: The subarray arr[left..right] is sorted
    //
    private static void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= left && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    //
    // Summary: Merges two sorted subarrays into one sorted subarray.
    // Precondition: arr[left..mid] and arr[mid+1..right] are sorted
    // Postcondition: arr[left..right] is sorted
    //
    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftPart = new int[n1];
        int[] rightPart = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftPart[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightPart[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            if (leftPart[i] <= rightPart[j]) {
                arr[k] = leftPart[i];
                i++;
            } else {
                arr[k] = rightPart[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = leftPart[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightPart[j];
            j++;
            k++;
        }
    }
}