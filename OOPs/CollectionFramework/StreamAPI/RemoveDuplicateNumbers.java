// Q4 — Remove Duplicate Numbers
//
// Create an ArrayList containing duplicate integers.
// Use Stream API to remove duplicate numbers.
// Print only unique numbers.
// Use distinct() and forEach().

import java.util.ArrayList;

public class RemoveDuplicateNumbers {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(2);
        nums.add(2);
        nums.add(4);
        nums.add(4);
        nums.add(8);
        nums.add(9);
        nums.add(11);
        nums.add(30);
        nums.add(100);
        nums.add(100);

        nums.stream() // Convert ArrayList into Stream
                .distinct() // Remove duplicate elements
                .forEach(n -> System.out.println(n)); // Print unique numbers
    }

}

/*
2
4
8
9
11
30
100
 */