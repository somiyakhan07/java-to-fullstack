package HashSet;
// Q — Basic HashSet
// Create a HashSet of Integer.
// Add 5 numbers.
// Add one duplicate number.
// Print the HashSet.

import java.util.HashSet;
import java.util.Set;

public class BasicHashSet {
    public static void main(String[] args) {

        Set<Integer> num = new HashSet<Integer>(); // create HashSet

        num.add(1); // add elements
        num.add(3);
        num.add(6);
        num.add(5);
        num.add(3); // duplicate value is ignored

        System.out.println(num); // print Set
    }
}

/*
O/P (possible):
[1, 3, 5, 6]

Explanation:
- HashSet does not allow duplicate elements.
- HashSet does not maintain insertion order.
- Output order is not guaranteed.
*/