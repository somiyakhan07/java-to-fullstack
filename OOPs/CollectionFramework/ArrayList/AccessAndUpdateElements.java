package ArrayList;
// Q — Access and Update Elements
// Create an ArrayList of String.
// Add 5 names.
// Print the first and last names.
// Update the second name

import java.util.ArrayList;

public class AccessAndUpdateElements { // main class
    public static void main(String[] args) { // main method
        ArrayList<String> a = new ArrayList<String>(); // create ArrayList of String
        // add String elements in ArrayList
        a.add("Aliya");
        a.add("Alina");
        a.add("Aliza");
        a.add("Ali");
        a.add("Ayan");

        System.out.println(a.get(0)); // fetch value at index 0
        System.out.println(a.get(4)); // fetch vlaue at index 4

        a.set(1, "Zoya"); // set or replace element at given index
        System.out.println(a); // print all elements of ArrayList

    }

}

/*
Aliya
Ayan
[Aliya, Alina, Zoya, Aliza, Ali, Ayan]

Explanation:
- add(index, element) -> Inserts a new element.
- set(index, element) -> Replaces an existing element.
*/