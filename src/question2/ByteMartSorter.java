package question2;

import java.util.Scanner;

//
// Title: ByteMartSorter
// Author: Atacan Cantürk
// ID: 44961322
//
public class ByteMartSorter {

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
        } else {
            mergeSort(arr, 0, arr.length - 1);
            printSales(arr);
        }
    }

    // RIGHT TO LEFT INSERTION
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

    // MERGE SORT
    public static void mergeSort(Product[] a, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(a, l, m);
            mergeSort(a, m + 1, r);
            merge(a, l, m, r);
        }
    }

    public static void merge(Product[] a, int l, int m, int r) {

        int n1 = m - l + 1;
        int n2 = r - m;

        Product[] L = new Product[n1];
        Product[] R = new Product[n2];

        for (int i = 0; i < n1; i++) L[i] = a[l + i];
        for (int j = 0; j < n2; j++) R[j] = a[m + 1 + j];

        int i = 0, j = 0, k = l;

        while (i < n1 && j < n2) {
            if (L[i].sales >= R[j].sales)
                a[k++] = L[i++];
            else
                a[k++] = R[j++];
        }

        while (i < n1) a[k++] = L[i++];
        while (j < n2) a[k++] = R[j++];
    }

    public static void printPrice(Product[] a) {
        System.out.println("Insertion Sort by Price (Ascending):");
        for (Product p : a) {
            System.out.println(p.name + " - " + p.category + " ($" + p.price + ")");
        }
    }

    public static void printSales(Product[] a) {
        System.out.println("Merge Sort by Sales Count (Descending):");
        for (Product p : a) {
            System.out.println(p.name + " - " + p.category + " (Sales: " + p.sales + ")");
        }
    }
}