package HashSet;
// Q — Set Size and Empty Check
// Create a HashSet of Integer.
// Add 5 numbers.
// Print its size.
// Check whether the Set is empty using isEmpty().

import java.util.Set;
import java.util.HashSet;

public class SetSizeAndEmptyCheck {
    public static void main(String[] args) {

        Set<Integer> nums = new HashSet<Integer>(); // create HashSet

        nums.add(34); // add numbers
        nums.add(45);
        nums.add(76);
        nums.add(92);
        nums.add(22);

        System.out.println("Size Of Nums: " + nums.size()); // count elements
        System.out.println("HashSet is empty: " + nums.isEmpty()); // check if empty
    }
}

/*
O/P-
Size Of Nums: 5
HashSet is empty: false

Explanation:
- size() → Returns the total number of elements.
- isEmpty() → Returns true if the Set has no elements; otherwise false.
*/