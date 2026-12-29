// Q5 — forEach with TreeSet
//
// Create a TreeSet of 5 numbers.
// Use forEach() to print all elements.
// Observe that TreeSet prints elements in ascending order.

// Q5 — forEach with TreeSet

import java.util.TreeSet;

public class ForEachTreeSet {
    public static void main(String[] args) {

        TreeSet<Integer> nums = new TreeSet<>(); // Create TreeSet

        // Add 5 numbers
        nums.add(10);
        nums.add(100);
        nums.add(50);
        nums.add(70);
        nums.add(30);

        nums.forEach(n -> System.out.println(n)); // Print each element using forEach()
    }
}

/*
O/P-
10
30
50
70
100

Explanation:
1. TreeSet stores unique elements in sorted order.
2. forEach() visits each element one by one.
3. Lambda expression (n ->) represents each number.
4. System.out.println() prints each number.
5. TreeSet maintains ascending order by default.
*/