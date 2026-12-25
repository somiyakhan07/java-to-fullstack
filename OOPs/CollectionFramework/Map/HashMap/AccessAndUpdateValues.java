// Q2 — Access and Update Values
// Create a HashMap<String, Integer>.
// Add 5 products with their prices.
// Get the price of one product using get().
// Update its price using put().
// Print the updated Map.

import java.util.HashMap;

public class AccessAndUpdateValues {
    public static void main(String[] args) {
        HashMap<String, Integer> products = new HashMap<>(); // create HashMap

        // Add 5 products with their prices
        products.put("Saree", 9000);
        products.put("Earrings", 1000);
        products.put("Ring", 50);
        products.put("Heels", 600);
        products.put("Watch", 2000);

        System.out.println("Saree Price: " + products.get("Saree")); // access price

        products.put("Saree", 10000); // update existing value
        System.out.println();

        // Print all products and their updated prices
        for (String items : products.keySet()) {
            System.out.println(items + " : " + products.get(items));
        }
    }
}

/*
O/P-
Saree Price: 9000

Earrings : 1000
Ring : 50
Watch : 2000
Heels : 600
Saree : 10000
*/