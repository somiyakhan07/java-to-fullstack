package ArrayList;
// Q — Remove Elements
// Create an ArrayList of Integer.
// Add 5 numbers.
// Remove one element by index.
// Print the updated ArrayList.

import java.util.ArrayList;

public class RemoveElements {
    public static void main(String[] args) {

        ArrayList<Integer> a = new ArrayList<Integer>(); // create ArrayList

        a.add(4); // add elements
        a.add(6);
        a.add(23);
        a.add(87);
        a.add(2);

        System.out.println(a); // print original ArrayList

        a.remove(1); // remove element at index 1 (value 6)

        System.out.println(a); // print updated ArrayList
    }
}

/*
O/P-
[4, 6, 23, 87, 2]
[4, 23, 87, 2]

Explanation:
- remove(index) removes the element at the specified index.
- After removal, the remaining elements automatically shift left.
*/