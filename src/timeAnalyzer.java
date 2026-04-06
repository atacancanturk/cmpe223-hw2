//
// Title: TimeAnalyzer class
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718 - 33943494414
// Section: 03
// Assignment: 2
// Description: This class measures sorting times of the hidden sorting methods
//              and returns median runtimes for more stable experimental results.
//
public class timeAnalyzer {

    //
    // Summary: Measures the running time of a sorting method once.
    // Precondition: method is between 1 and 5, arr is not null
    // Postcondition: Returns the elapsed time in milliseconds
    //
    public static long measure(int method, int[] arr, int code) {
        long start = System.currentTimeMillis();
        callSort(method, arr, code);
        long end = System.currentTimeMillis();

        return end - start;
    }

    //
    // Summary: Measures a sorting method several times and returns the median runtime.
    // Precondition: method is between 1 and 5, original is not null
    // Postcondition: Returns the median runtime of 5 executions
    //
    public static long medianTime(int method, int[] original, int code) {
        long[] times = new long[5];

        for (int i = 0; i < 5; i++) {
            int[] copy = arrayGenerator.copyArray(original);
            times[i] = measure(method, copy, code);
        }

        sortTimes(times);
        return times[2];
    }

    //
    // Summary: Calls one of the hidden sorting methods from the JAR file.
    // Precondition: method is between 1 and 5
    // Postcondition: The given array is sorted
    //
    public static void callSort(int method, int[] arr, int code) {
        if (method == 1) {
            SortingAlgorithms.sort1(arr, code);
        } else if (method == 2) {
            SortingAlgorithms.sort2(arr, code);
        } else if (method == 3) {
            SortingAlgorithms.sort3(arr, code);
        } else if (method == 4) {
            SortingAlgorithms.sort4(arr, code);
        } else if (method == 5) {
            SortingAlgorithms.sort5(arr, code);
        }
    }

    //
    // Summary: Sorts an array of time values in ascending order.
    // Precondition: arr is not null
    // Postcondition: Time values are sorted from smallest to largest
    //
    public static void sortTimes(long[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    long temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}