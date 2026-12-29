// Q3 — forEach with ArrayList of Integers
//
// Create an ArrayList of 5 numbers.
// Use forEach() to print the square of each number.
// Do not modify the original list.

// Q3 — forEach with ArrayList of Integers

import java.util.ArrayList;

public class ForEachSquareNumbers {
    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>(); // Create ArrayList

        // Add 5 numbers
        nums.add(4);
        nums.add(9);
        nums.add(16);
        nums.add(25);
        nums.add(36);

        nums.forEach(num -> System.out.println(num * num)); // Print square of each number
    }
}

/*
O/P-
16
81
256
625
1296
*/