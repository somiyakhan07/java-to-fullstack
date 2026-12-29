// Q1 — forEach with ArrayList
//
// Create an ArrayList of 5 student names.
// Use forEach() with a lambda expression.
// Print each student name.

import java.util.List;
import java.util.ArrayList;

public class ForEachArrayList {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>(); // Create ArrayList of String

        // Add 5 student names
        names.add("Mina");
        names.add("Tina");
        names.add("Hina");
        names.add("Sina");
        names.add("Rina");

        names.forEach(name -> System.out.println(name)); // Print each name using lambda
    }
}

/*
O/P-
Mina
Tina
Hina
Sina
Rina


Explanation:
1. ArrayList stores 5 student names.
2. forEach() visits each element of the ArrayList.
3. Lambda expression (names ->) represents each element one by one.
4. System.out.println() prints each student name.
*/