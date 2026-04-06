
import java.util.Random;

//
// Title: ArrayGenerator class
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718 - 33943494414
// Section: 03
// Assignment: 2
// Description: This class generates ascending, descending, and random integer arrays
//              for sorting experiments. It also creates copies of arrays so that each
//              sorting algorithm works on the same data.
//
public class arrayGenerator {

    //
    // Summary: Generates an ascending array of the given size.
    // Precondition: size > 0
    // Postcondition: Returns an array containing 1, 2, 3, ..., size
    //
    public static int[] generateAscendingArray(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = i + 1;
        }

        return arr;
    }

    //
    // Summary: Generates a descending array of the given size.
    // Precondition: size > 0
    // Postcondition: Returns an array containing size, size-1, ..., 1
    //
    public static int[] generateDescendingArray(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = size - i;
        }

        return arr;
    }

    //
    // Summary: Generates a random integer array of the given size.
    // Precondition: size > 0
    // Postcondition: Returns an array filled with random integers
    //
    public static int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(size * 10);
        }

        return arr;
    }

    //
    // Summary: Creates a copy of the given array.
    // Precondition: original is not null
    // Postcondition: Returns a new array with the same contents
    //
    public static int[] copyArray(int[] original) {
        int[] copy = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }

        return copy;
    }
}