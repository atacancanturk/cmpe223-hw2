//
// Title: SortingAlgorithmTester class
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718 - 33943494414
// Section: 03
// Assignment: 2
// Description: This class tests the hidden sorting algorithms in the JAR file
//              with ascending, descending, and random arrays of different sizes.
//              It also compares the custom hybrid sorter.
//

public class sortingAlgorithmTester {

    private static final int PERSONAL_CODE = 19426035; // kendi 8 haneli kodunuzla değiştirin
    private static final int[] SIZES = {100, 500, 1000, 2000, 5000};

    public static void main(String[] args) {

        System.out.println("========== QUESTION 1 SORTING EXPERIMENT ==========\n");

        for (int method = 1; method <= 5; method++) {
            System.out.println("========================================");
            System.out.println("Testing sort" + method);
            System.out.println("========================================");

            testMethod(method, "ascending");
            testMethod(method, "descending");
            testMethod(method, "random");

            System.out.println();
        }

        System.out.println("========================================");
        System.out.println("Testing Hybrid Sort");
        System.out.println("========================================");

        testHybrid("ascending");
        testHybrid("descending");
        testHybrid("random");
    }

    //
    // Summary: Tests one hidden sort method on a given input type for all sizes.
    // Precondition: method is between 1 and 5
    // Postcondition: Prints runtime results to the console
    //
    public static void testMethod(int method, String type) {
        System.out.println("Input type: " + type);
        System.out.println("Size\tTime(ms)");

        for (int size : SIZES) {
            int[] arr = createArray(type, size);
            long time = timeAnalyzer.medianTime(method, arr, PERSONAL_CODE);
            System.out.println(size + "\t" + time);
        }

        System.out.println();
    }

    //
    // Summary: Tests the hybrid sorting algorithm on a given input type.
    // Precondition: type is ascending, descending, or random
    // Postcondition: Prints runtime results to the console
    //
    public static void testHybrid(String type) {
        System.out.println("Input type: " + type);
        System.out.println("Size\tTime(ms)");

        for (int size : SIZES) {
            int[] arr = createArray(type, size);

            long[] times = new long[5];

            for (int i = 0; i < 5; i++) {
                int[] copy = arrayGenerator.copyArray(arr);

                long start = System.currentTimeMillis();
                hybridSorter.hybridSort(copy);
                long end = System.currentTimeMillis();

                times[i] = end - start;
            }

            timeAnalyzer.sortTimes(times);
            System.out.println(size + "\t" + times[2]);
        }

        System.out.println();
    }

    //
    // Summary: Creates an array according to the requested input type.
    // Precondition: type is ascending, descending, or random
    // Postcondition: Returns an array of the given type and size
    //
    public static int[] createArray(String type, int size) {
        if (type.equals("ascending")) {
            return arrayGenerator.generateAscendingArray(size);
        } else if (type.equals("descending")) {
            return arrayGenerator.generateDescendingArray(size);
        } else {
            return arrayGenerator.generateRandomArray(size);
        }
    }
}