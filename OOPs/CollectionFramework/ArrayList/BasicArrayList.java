package ArrayList;
// Q — Basic ArrayList
// Create an ArrayList of Integer.
// Add 5 numbers.
// Print the ArrayList.

import java.util.ArrayList;

public class BasicArrayList { // main class
    public static void main(String[] args) { // main method

        ArrayList<Integer> a = new ArrayList<Integer>(); // create ArrayList

        a.add(3); // add elements
        a.add(9);
        a.add(5);
        a.add(7);
        a.add(2);

        System.out.println(a); // print ArrayList
    }
}

/*
O/P-
[3, 9, 5, 7, 2]

Explanation:
- ArrayList is dynamic, unlike an array.
We don't need to mention a fixed size before adding elements.
- ArrayList<Integer> stores Integer values.
- add() adds elements to the list.
- ArrayList automatically adjusts its size.

*/