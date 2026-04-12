//
// Title: SortingAlgorithmTester class
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718 - 33943494414
// Section: 03
// Assignment: 2
// Description: This class executes tests on the sorting algorithms inside the JAR
//                file using ascending, descending, and random arrays of various sizes.
//                It also conducts a comparison test against the custom hybrid sorting algorithm.
//

public class SortingAlgorithmTester {

    private static final int PERSONAL_CODE = 44961322; // Atacan Cantürk: 44961322 - Elif Seden Yurtseven: 90635419
    private static final int[] SIZES = {1000, 5000, 10000};

    public static void main(String[] args) {


        for (int method = 1; method <= 5; method++) {
            System.out.println("Testing sort" + method);

            testMethod(method, "ascending");
            testMethod(method, "descending");
            testMethod(method, "random");

            System.out.println();
        }

        System.out.println("Testing Hybrid Sort");

        testHybrid("ascending");
        testHybrid("descending");
        testHybrid("random");
    }

    // Summary: Test a single hidden sort on a specified input type for all sizes.
    // Precondition: Method must be within 1 and 5.
    // Postcondition: Results printed to standard output.

    public static void testMethod(int method, String type) {
        System.out.println("Input type: " + type);
        System.out.println("Size\tTime(ms)");

        for (int size : SIZES) {
            int[] arr = createArray(type, size);
            long time = TimeAnalyzer.medianTime(method, arr, PERSONAL_CODE);

            if (time == -1) {
                System.out.println(size + "\tSTACK_OVERFLOW");
            } else {
                System.out.println(size + "\t" + time);
            }
        }

        System.out.println();
    }

    // Summary: Test hybrid sort on a specified input type.
    // Precondition: Input type must be ascending, descending, or random.
    // Postcondition: Results printed to standard output.

    public static void testHybrid(String type) {
        System.out.println("Input type: " + type);
        System.out.println("Size\tTime(ms)");

        for (int size : SIZES) {
            int[] arr = createArray(type, size);

            long[] times = new long[5];

            for (int i = 0; i < 5; i++) {
                int[] copy = ArrayGenerator.copyArray(arr);

                long start = System.currentTimeMillis();
                HybridSorter.hybridSort(copy);
                long end = System.currentTimeMillis();

                times[i] = end - start;
            }

            TimeAnalyzer.sortTimes(times);
            System.out.println(size + "\t" + times[2]);
        }

        System.out.println();
    }

    // Summary: Generate array based on a requested input type.
    // Precondition: Type is either ascending, descending or random.
    // Postcondition: Returns an array of the desired type and size.

    public static int[] createArray(String type, int size) {
        if (type.equals("ascending")) {
            return ArrayGenerator.generateAscendingArray(size);
        } else if (type.equals("descending")) {
            return ArrayGenerator.generateDescendingArray(size);
        } else {
            return ArrayGenerator.generateRandomArray(size);
        }
    }
}