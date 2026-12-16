package ArrayList;
// Q — Search an Element
// Create an ArrayList of String.
// Add 5 fruits.
// Check whether "Apple" exists using contains().
// Print an appropriate message

import java.util.ArrayList;

public class SearchAnElement {
    public static void main(String[] args) {
        ArrayList<String> f = new ArrayList<String>(); // create ArrayList
        // add elements in ArrayList of String
        f.add("Apple");
        f.add("Mango");
        f.add("Grapes");
        f.add("Pineapple");
        f.add("Orange");

        System.out.print("It contains apple: ");
        System.out.println(f.contains("Apple")); // check if ArrayList contains an element
        
    }
    
}

/*
O/P-
It contains apple: true

Explanation:
- contains() returns true if the element exists.
- It returns false if the element does not exist.
- String comparison is case-sensitive ("Apple" and "apple" are different).
*/