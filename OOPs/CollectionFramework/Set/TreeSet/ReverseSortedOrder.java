// Q — Reverse Sorted Order
// Create a TreeSet of Integer.
// Add 7 numbers in random order.
// Print the elements in ascending order.
// Use descendingSet() to print them in descending order.

import java.util.TreeSet;

public class ReverseSortedOrder { // Main class
    public static void main(String[] args) { // Main method

        TreeSet<Integer> nums = new TreeSet<Integer>(); // Create TreeSet

        // Add elements in TreeSet
        nums.add(32);
        nums.add(45);
        nums.add(53);
        nums.add(98);
        nums.add(13);
        nums.add(903);
        nums.add(743);

        System.out.println("Ascending Order");
        System.out.println(nums); // Print ascending order
        System.out.println();

        System.out.println("Descending Order");
        System.out.println(nums.descendingSet()); // Print descending order
    }
}

/*
O/P:
Ascending Order
[13, 32, 45, 53, 98, 743, 903]

Descending Order
[903, 743, 98, 53, 45, 32, 13]

Explanation:
- TreeSet stores elements in ascending order by default.
- descendingSet() returns elements in descending order.
- Original TreeSet remains in ascending order.
*/