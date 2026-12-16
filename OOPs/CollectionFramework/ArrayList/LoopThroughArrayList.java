package ArrayList;
// Q — Loop Through ArrayList
// Create an ArrayList of Integer.
// Add 5 numbers.
// Print all elements using a for loop.
// Also calculate their sum.

import java.util.ArrayList;

public class LoopThroughArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> i = new ArrayList<Integer>(); // create ArrayList
        // add element in ArrayList
        i.add(20);
        i.add(200);
        i.add(30);
        i.add(10);
        i.add(30);

        int sum = 0; // store total sum
        for (int n : i) { // visit each element in ArrayList
            System.out.println(n); // print each element
            sum = sum + n; // add elements to sum 
        }

        System.out.println("Sum of total elements: " + sum); // print total sum
    }

}

/*
20
200
30
10
30
Sum of total elements: 290
*/