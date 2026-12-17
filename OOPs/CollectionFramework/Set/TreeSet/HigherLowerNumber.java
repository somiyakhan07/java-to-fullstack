// Q — Find Next Higher and Lower Number
// Create a TreeSet of Integer.
// Add numbers: 10, 20, 30, 40, 50.
// Find the next higher number than 25 using higher().
// Find the next lower number than 25 using lower().
// Print both results.

import java.util.TreeSet;

public class HigherLowerNumber { // Main class
    public static void main(String[] args) { // Main method

        TreeSet<Integer> nums = new TreeSet<Integer>(); // Create TreeSet

        // Add numbers
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);

        System.out.println("Find Higher Number Than 25: " + nums.higher(25)); // Next greater number
        System.out.println("Find Lower Number Than 25: " + nums.lower(25)); // Next smaller number
    }
}

/*
O/P:
Find Higher Number Than 25: 30
Find Lower Number Than 25: 20
*/