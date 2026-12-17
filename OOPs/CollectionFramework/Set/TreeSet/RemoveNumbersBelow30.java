// Q — Remove Numbers Below 30
// Create a TreeSet of Integer.
// Add 10, 20, 30, 40, 50, 60.
// Remove all numbers below 30 using removeIf().
// Print the updated TreeSet.

import java.util.TreeSet;

public class RemoveNumbersBelow30 { // Main class
    public static void main(String[] args) { // Main method

        TreeSet<Integer> nums = new TreeSet<Integer>(); // Create TreeSet

        // Add numbers
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);
        nums.add(60);

        System.out.println(nums); // Print all elements
        System.out.println();

        nums.removeIf(n -> n < 30); // Remove numbers below 30

        System.out.println(nums); // Print updated TreeSet
    }
}

/*
O/P:
[10, 20, 30, 40, 50, 60]

[30, 40, 50, 60]

Explanation:
- removeIf() removes elements based on a condition.
- n -> n < 30 checks each element.
- Only numbers smaller than 30 are removed
*/