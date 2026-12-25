// Create a TreeMap<Integer, String>.
// Add 5 student roll numbers and names in random order.
// Print the Map.
// Use firstKey() to print the smallest roll number.
// Use lastKey() to print the largest roll number.

import java.util.TreeMap;

public class SortedKeys {
    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>(); // stores keys in sorted order

        // Add 5 key-value pairs in random order
        students.put(1, "Neha");
        students.put(5, "Seema");
        students.put(2, "Kajal");
        students.put(4, "Johar");
        students.put(3, "Aryan");

        // Print entries in ascending key order
        for (int rollno : students.keySet()) {
            System.out.println(rollno + " : " + students.get(rollno));
        }

        System.out.println("Smallest Roll Number: " + students.firstKey()); // smallest key
        System.out.println("Largest Roll Number: " + students.lastKey()); // largest key
    }
}

/*
O/P-
1 : Neha
2 : Kajal
3 : Aryan
4 : Johar
5 : Seema

Smallest Roll Number: 1
Largest Roll Number: 5 

Explanation:
- TreeMap automatically sorts keys in ascending order.
- firstKey() returns the smallest key.
- lastKey() returns the largest key.
- Values are not sorted; only keys are sorted.
*/
