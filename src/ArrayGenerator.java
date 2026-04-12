import java.util.Random;

//
// Title: ArrayGenerator class
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718 - 33943494414
// Section: 03
// Assignment: 2
// Description: This class produces ascending, descending, and random integer arrays
//                for sorting tests. In addition, this class duplicates arrays to make sure
//                each sorting method uses identical datasets.
//
public class ArrayGenerator {

    // Summary: Produces an increasing sequence of elements with the specified size.
    // Precondition: size > 0
    // Postcondition: Returns an array with elements {1, 2, 3,..., size}

    public static int[] generateAscendingArray(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = i + 1;
        }

        return arr;
    }

    // Summary: Produces a decreasing sequence of elements with the specified size.
    // Precondition: size > 0
    // Postcondition: Returns an array with elements {size, size - 1, ... , 1}

    public static int[] generateDescendingArray(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = size - i;
        }

        return arr;
    }

    // Summary: Produces a random integer array with the specified size.
    // Precondition: size > 0
    // Postcondition: Returns an array with randomly generated elements

    public static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(size * 10);
        }

        return arr;
    }

    // Summary: Copies the array from the input parameter.
    // Precondition: original != null
    // Postcondition: Returns a copy of the original array

    public static int[] copyArray(int[] original) {
        int[] copy = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }

        return copy;
    }
}