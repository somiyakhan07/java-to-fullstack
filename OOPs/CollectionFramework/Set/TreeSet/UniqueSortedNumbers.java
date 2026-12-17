// Q - Unique Sorted Numbers
// Create a TreeSet of Integer.
// Add 8 numbers in random order.
// Include some duplicate numbers.
// Print the TreeSet.
// Observe sorting and duplicate removal.

import java.util.Set;
import java.util.TreeSet;

public class UniqueSortedNumbers { // Main class
    public static void main(String[] args) { // Main method

        Set<Integer> nums = new TreeSet<Integer>(); // Create TreeSet of Integer

        // Add elements in TreeSet
        nums.add(2);
        nums.add(5);
        nums.add(34);
        nums.add(90);
        nums.add(7);
        nums.add(2);
        nums.add(67);
        nums.add(7);

        // Print all elements in TreeSet
        System.out.println(nums);
    }
}

/*
O/P:
[2, 5, 7, 34, 67, 90]

Explanation:
- TreeSet does not allow duplicate elements.
- It stores only unique values.
- It automatically sorts elements in ascending order.
*/