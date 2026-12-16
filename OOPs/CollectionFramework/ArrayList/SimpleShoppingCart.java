package ArrayList;
// Q — Simple Shopping Cart
// Create an ArrayList of String.
// Add 5 products.
// Remove one product.
// Check whether a particular product exists.
// Print all remaining products and total size.

import java.util.ArrayList; // import ArrayList

public class SimpleShoppingCart {
    public static void main(String[] args) {

        ArrayList<String> product = new ArrayList<String>(); // create ArrayList

        product.add("Sampoo"); // add products
        product.add("Table");
        product.add("Watch");
        product.add("Sunscreen");
        product.add("Jacket");

        System.out.println(product); // print all products
        System.out.println();

        System.out.println("Removed Table");
        product.remove("Table"); // remove Table
        System.out.println(product); // print updated list
        System.out.println();

        System.out.println("It Contains Watch: " + product.contains("Watch")); // check product
        System.out.println();

        System.out.println("Total Products: " + product.size()); // print total count
        System.out.println("Products: " + product); // print remaining products
    }
}

/*
O/P-
[Sampoo, Table, Watch, Sunscreen, Jacket]

Removed Table
[Sampoo, Watch, Sunscreen, Jacket]

It Contains Watch: true

Total Products: 4
Products: [Sampoo, Watch, Sunscreen, Jacket]

Explanation:
- remove("Table") removes the matching product.
- contains("Watch") checks whether Watch exists.
- size() returns the total number of elements.
*/