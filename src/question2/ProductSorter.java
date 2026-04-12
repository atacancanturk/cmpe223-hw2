import java.util.Scanner;

// Title: ProductSorter class
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718 - 33943494414
// Section: 03
// Assignment: 2
// Description: This class is responsible for managing the overall sorting system for products.
//              It reads product data, applies sorting algorithms, and prints the results.
// Two sorting methods are implemented: Insertion Sort (right-to-left) for sorting by price (ascending) Merge Sort for sorting by sales count (descending)

public class ProductSorter {


    //Summary: The products info is read from input and sorted according to the chosen algorithm.
    // Precondition: Input should be in the form specified by the homework assignment.
    // Postcondition: Products are sorted and outputted accordingly

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        Product[] arr = new Product[n];

        for (int i = 0; i < n; i++) {
            String[] p = sc.nextLine().split(",");

            arr[i] = new Product(
                    p[0],
                    p[1],
                    Double.parseDouble(p[2]),
                    Integer.parseInt(p[3]),
                    Integer.parseInt(p[4])
            );
        }

        int type = Integer.parseInt(sc.nextLine());

        if (type == 1) {
            insertion(arr);
            printPrice(arr);
        } else if (type == 2) {
            mergeSort(arr, 0, arr.length - 1);
            printSales(arr);
        }

        sc.close();
    }

    //Summary: Right to Left Insertion Sort Algorithm that sorts products according to their prices in ascending order.
    //Precondition: a cannot be null
    //Postcondition: The array ‘a’ is sorted according to the price of each product in ascending order

    public static void insertion(Product[] a) {
        for (int i = a.length - 2; i >= 0; i--) {
            Product key = a[i];
            int j = i + 1;

            while (j < a.length && a[j].compareTo(key) < 0) {
                a[j - 1] = a[j];
                j++;
            }

            a[j - 1] = key;
        }
    }

    //Summary: Merge Sort algorithm sorts products according to their sales count in descending order.
    //Precondition: a cannot be null; l and r are valid indexes of the array ‘a’.
    //Postcondition: The subarray a[l … r] is sorted in descending order according to the sales count.

    public static void mergeSort(Product[] a, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(a, l, m);
            mergeSort(a, m + 1, r);
            merge(a, l, m, r);
        }
    }

    //Summary: This algorithm merges two already sorted arrays and makes them one array sorted according to sales count in descending order.
    //Precondition: The subarrays a[l…m] and a[m+1…r] are already sorted according to the sales count.
    //Postcondition: The subarray a[l…r] is sorted according to sales count in descending order.

    public static void merge(Product[] a, int l, int m, int r) {

        int n1 = m - l + 1;
        int n2 = r - m;

        Product[] left = new Product[n1];
        Product[] right = new Product[n2];

        for (int i = 0; i < n1; i++) {
            left[i] = a[l + i];
        }

        for (int j = 0; j < n2; j++) {
            right[j] = a[m + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = l;

        while (i < n1 && j < n2) {
            if (left[i].salesCount >= right[j].salesCount) {
                a[k] = left[i];
                i++;
            } else {
                a[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            a[k] = left[i];
            i++;
            k++;
        }

        while (j < n2) {
            a[k] = right[j];
            j++;
            k++;
        }
    }

    //Summary: Output the sorted products info according to the price
    //Precondition: a cannot be null
    //Postcondition: Output sorted products according to the price

    public static void printPrice(Product[] a) {
        System.out.println("Insertion Sort by Price (Ascending):");
        for (Product p : a) {
            System.out.printf("%s - %s ($%.2f)%n", p.productName, p.category, p.price);
        }
    }

    //Summary: Output the sorted products info according to their sales count
    //Precondition: a cannot be null
    //Postcondition: Output sorted products according to their sales count

    public static void printSales(Product[] a) {
        System.out.println("Merge Sort by Sales Count (Descending):");
        for (Product p : a) {
            System.out.println(p.productName + " - " + p.category + " (Sales: " + p.salesCount + ")");
        }
    }
}