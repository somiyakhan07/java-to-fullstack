// Q2 — Square of Numbers
//
// Create an ArrayList of 5 integers.
// Use Stream API to calculate the square of each number.
// Print the squared numbers.
// Use map() and forEach().

// Q2 — Square of Numbers
//
// Create an ArrayList of 5 integers.
// Use Stream API to calculate the square of each number.
// Print the squared numbers.
// Use map() and forEach().

import java.util.ArrayList;

public class SquareOfNumbers {
    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>(); // Create ArrayList

        // Add 5 numbers
        nums.add(23);
        nums.add(4);
        nums.add(10);
        nums.add(15);
        nums.add(21);

        nums.stream() // Convert List into Stream
            .map(n -> n * n) // Calculate square of each number
            .forEach(n -> System.out.println(n)); // Print squared numbers
    }
}

/*
O/P-
529
16
100
225
441 */