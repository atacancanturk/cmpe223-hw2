// Title: Product
// Author: Atacan Cantürk - Elif Seden Yurtseven
// ID: 19426035718-33943494414
// Section: 03
// Assignment: 2
// Description: This class represents a product in the system. Each product contains
// basic attributes such as name, category, price, stock quantity, and sales count.
// The class implements Comparable interface to allow sorting based on price.

public class Product implements Comparable<Product> {

    String productName;
    String category;
    double price;
    int stockQuantity;
    int salesCount;

    public Product(String productName, String category, double price, int stockQuantity, int salesCount) {
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.salesCount = salesCount;
    }

    //Summary: This product is compared with another product based on their prices.
    //Pre-condition: o should not be null.
    //Post-condition: A negative, zero, or positive value is returned based on price comparison.

    public int compareTo(Product o) {
        if (this.price < o.price) {
            return -1;
        }
        if (this.price > o.price) {
            return 1;
        }
        return 0;
    }
}