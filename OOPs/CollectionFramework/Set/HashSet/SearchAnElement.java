package HashSet;
// Q — Search an Element
// Create a HashSet of String.
// Add 5 fruits.
// Check whether "Apple" exists using contains().
// Print an appropriate message.

import java.util.HashSet;
import java.util.Set;

public class SearchAnElement {
    public static void main(String[] args) {

        Set<String> fruits = new HashSet<String>(); // create HashSet of String

        // add Fruits in HashSet
        fruits.add("Apple");
        fruits.add("Strawberry");
        fruits.add("Berry");
        fruits.add("Orange");
        fruits.add("Mango");


        // Checks If it contains a certain fruit
        System.out.println("It Contains Apple: " + fruits.contains("Apple"));
        

    }
    
}

/*
O/P-
It Contains Strawberry: true
*/