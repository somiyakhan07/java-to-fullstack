// Q5 — Map Size and Empty Check
// Create a HashMap<Integer, String>.
// Add 5 key-value pairs.
// Print the size using size().
// Check whether the Map is empty using isEmpty().

import java.util.HashMap;

public class CheckMapSizeAndEmpty {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>(); // create HashMap

        // Add 5 key-value pairs (roll number -> student name)
        students.put(1, "Neha");
        students.put(2, "Seema");
        students.put(3, "Kajal");
        students.put(4, "Johar");
        students.put(5, "Aryan");

        System.out.println("Total Number Of Students: " + students.size()); // count entries
        System.out.println("Is Empty: " + students.isEmpty()); // check whether Map is empty
    }
}

/*
O/P-
Total Numbers Of Students: 5
IsEmpty: false

Explanation:
- size() returns the total number of key value pairs.
- isEmpty() returns true if the Map has no entries; otherwise, it returns false.
*/