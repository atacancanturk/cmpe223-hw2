//
// Title: TimeAnalyzer class
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718 - 33943494414
// Section: 03
// Assignment: 2
// Description: This class determines the time taken by the sorting methods inside the
//                JAR file and provides the median value of each run.
//
public class TimeAnalyzer {


    // Summary: Runs the selected sorting algorithm one time and determines its running time
    // Precondition: method is between 1 and 5, arr is not null
    // Postcondition: The time in milliseconds is returned

    public static long measure(int method, int[] arr, int code) {
        try {
            long start = System.currentTimeMillis();
            callSort(method, arr, code);
            long end = System.currentTimeMillis();

            return end - start;
        } catch (StackOverflowError e) {
            return -1;
        }
    }


    // Summary: Runs the selected sorting algorithm multiple times and determines the median time of execution
    // Precondition: method is between 1 and 5, original is not null
    // Postcondition: The median running time for 5 execution times is returned

    public static long medianTime(int method, int[] original, int code) {
        long[] times = new long[5];
        int validCount = 0;

        for (int i = 0; i < 5; i++) {
            int[] copy = ArrayGenerator.copyArray(original);
            long time = measure(method, copy, code);

            if (time != -1) {
                times[validCount] = time;
                validCount++;
            }
        }

        if (validCount == 0) {
            return -1;
        }

        long[] validTimes = new long[validCount];
        for (int i = 0; i < validCount; i++) {
            validTimes[i] = times[i];
        }

        sortTimes(validTimes);
        return validTimes[validCount / 2];
    }


    // Summary: Invokes one of the private sorting algorithms stored in a JAR file
    // Precondition: method is between 1 and 5
    // Postcondition: The input array is sorted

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


    // Summary: Sorts the array containing time values in ascending order
    // Precondition: arr is not null
    // Postcondition: Time values are sorted in ascending order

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