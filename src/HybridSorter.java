//
// Title: HybridSorter class
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718 - 33943494414
// Section: 03
// Assignment: 2
// Description: This class contains a hybrid sorting algorithm that utilizes
//                Merge Sort and Insertion Sort. The larger arrays are sorted using Merge Sort,
//                whereas smaller arrays are sorted using Insertion Sort.
//
public class HybridSorter {

    private static final int THRESHOLD = 20;

    // Summary: The entire array is sorted by hybrid sorting.
    // Pre-condition: arr is non-null
    // Post-condition: arr is sorted in ascending order

    public static void hybridSort(int[] arr) {
        sort(arr, 0, arr.length - 1);
    }

    // Summary: Sorts the sub-arrays by merge sort and then resorts the sub-array by insertion sort if the size of the sub-array is small.
    // Pre-condition: Both left and right are valid indices
    // Post-condition: The sub-array arr[left...right] is sorted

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

    // Summary: The sub-array is sorted by Insertion sort.
    // Pre-condition: left and right are both valid indices
    // Post-condition: The sub-array arr[left...right] is sorted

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

    // Summary: Two sorted sub-arrays are merged into a sorted sub-array.
    // Pre-condition: Sub-arrays arr[left...mid] and arr[mid+1...right] are sorted
    // Post-condition: Sub-array arr[left...right] is sorted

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