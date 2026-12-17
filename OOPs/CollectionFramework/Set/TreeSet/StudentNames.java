// Q — Student Names
// Create a TreeSet of String.
// Add 5 student names.
// Add one duplicate name.
// Print all names.
// Observe alphabetical sorting.

import java.util.TreeSet;

public class StudentNames { // Main class
    public static void main(String[] args) { // Main method

        TreeSet<String> names = new TreeSet<String>(); // Create TreeSet

        // Add student names
        names.add("lina");
        names.add("vinay");
        names.add("anita");
        names.add("angoori");
        names.add("vibhu");
        names.add("vibhu"); // Duplicate name is ignored

        System.out.println(names); // Print names in alphabetical order
    }
}

/*
O/P:
[angoori, anita, lina, vibhu, vinay]

Explanation:
- TreeSet stores unique names.
- It automatically sorts names alphabetically.
*/