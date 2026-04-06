package question2;

//
// Title: Product
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718-33943494414
// Section: 03
// Assignment: 2
// Description:
//
public class Product implements Comparable<Product> {

    String name;
    String category;
    double price;
    int stock;
    int sales;

    public Product(String n, String c, double p, int s, int sc) {
        name = n;
        category = c;
        price = p;
        stock = s;
        sales = sc;
    }

    public int compareTo(Product o) {
        if (this.price < o.price) return -1;
        if (this.price > o.price) return 1;
        return 0;
    }
}
