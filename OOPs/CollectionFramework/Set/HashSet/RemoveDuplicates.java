package HashSet;
// Q — Remove Duplicates
// Create an ArrayList of Integer.
// Add some duplicate numbers.
// Create a HashSet using the ArrayList.
// Print the HashSet.
// Observe how duplicates are removed.

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates { // Main class
    public static void main(String[] args) { // Main method

        ArrayList<Integer> nums = new ArrayList<Integer>(); // Create ArrayList

        // Add duplicate numbers
        nums.add(44);
        nums.add(44);
        nums.add(23);
        nums.add(6536);
        nums.add(33);
        nums.add(536);
        nums.add(23);

        System.out.println("Print Using ArrayList");
        System.out.println(nums); // Prints all elements, including duplicates
        System.out.println();

        Set<Integer> a = new HashSet<Integer>(nums); // Removes duplicates automatically

        System.out.println("Print Using HashSet");
        System.out.println(a); // Prints unique elements
    }
}

/*
O/P-
Print Using ArrayList
[44, 44, 23, 6536, 33, 536, 23]

Print Using HashSet
[33, 23, 6536, 536, 44]

Explanation:
- ArrayList allows duplicate elements.
- HashSet stores only unique elements and removes duplicates automatically.
- HashSet does not guarantee insertion order.
// */