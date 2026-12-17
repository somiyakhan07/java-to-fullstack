package HashSet;
// Q — Loop Through Set
// Create a HashSet of Integer.
// Add 5 numbers.
// Print all elements using a for-each loop.

import java.util.Set;
import java.util.HashSet;

public class LoopThroughSet {
    public static void main(String[] args) {

        Set<Integer> nums = new HashSet<Integer>(); // create HashSet

        nums.add(45); // add numbers
        nums.add(5);
        nums.add(67);
        nums.add(876);
        nums.add(98);

        for (int n : nums) { // visit each element
            System.out.println(n); // print element
        }
    }
}

/*
O/P-
98
67
5
876
45

Explanation: 
- HashSet does not guarantee output order
- For-each loop visits every element in the Set.
- HashSet does not maintain insertion order.
*/