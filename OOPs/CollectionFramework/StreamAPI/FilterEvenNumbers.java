// Q1 — Filter Even Numbers
//
// Create an ArrayList of 10 integers.
// Use Stream API to filter and print only even numbers.
// Use filter() and forEach().

// Q1 — Filter Even Numbers
//
// Create an ArrayList of 10 integers.
// Use Stream API to filter and print only even numbers.
// Use filter() and forEach().

import java.util.List;
import java.util.ArrayList;

public class FilterEvenNumbers { // Main class
    public static void main(String[] args) { // Main method

        List<Integer> nums = new ArrayList<>(); // Create ArrayList

        // Add 10 numbers
        nums.add(1);
        nums.add(457);
        nums.add(67);
        nums.add(234);
        nums.add(85);
        nums.add(47);
        nums.add(20);
        nums.add(27);
        nums.add(49);
        nums.add(04);

        nums.stream() // Convert List into Stream
            .filter(n -> n % 2 == 0) // Filter only even numbers
            .forEach(n -> System.out.println(n)); // Print each even number
    }
}

/*
O/P-
234
20
4 */