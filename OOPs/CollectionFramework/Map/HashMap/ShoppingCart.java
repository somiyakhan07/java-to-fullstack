// Q7 — Simple Shopping Cart
// Create a HashMap<String, Integer>.
// Store product names and their quantities.
// Add 4 products.
// Update the quantity of one product.
// Remove one product.
// Print the final shopping cart.

import java.util.HashMap;

public class ShoppingCart {
    public static void main(String[] args) {
        HashMap<String, Integer> products = new HashMap<>(); // create shopping cart

        // Add 4 products with quantities
        products.put("Earrings", 100);
        products.put("Ring", 50);
        products.put("Heels", 30);
        products.put("Watch", 500);

        // Update Ring quantity
        products.put("Ring", 100);

        // Remove one product
        products.remove("Heels");

        System.out.println("Final Shopping Cart");

        // Print final products and quantities
        for (String items : products.keySet()) {
            System.out.println(items + " : " + products.get(items));
        }
    }
}

/*
O/P-
Final Shopping Cart
Earrings : 100
Ring : 100
Watch : 500
*/