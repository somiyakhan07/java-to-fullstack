// Q6 — Loop Through Map
// Create a HashMap<Integer, String>.
// Add 5 student roll numbers and names.
// Use keySet() to loop through all keys.
// Print each key and its corresponding value using get().

import java.util.HashMap;

public class LoopThroughMap {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>(); // create HashMap

        // Add 5 key-value pairs (roll number -> student name)
        students.put(1, "Neha");
        students.put(2, "Seema");
        students.put(3, "Kajal");
        students.put(4, "Johar");
        students.put(5, "Aryan");

        System.out.println("Student List");

        // Loop through all keys and get their corresponding values
        for (int rollNo : students.keySet()) {
            System.out.println(rollNo + " : " + students.get(rollNo));
        }
    }
}

/*
O/P-
Student List
1 : Neha
2 : Seema
3 : Kajal
4 : Johar
5 : Aryan

Explanation:
- keySet() returns all keys from the Map.
- get(rollNo) gets the value associated with that key.
- Your enhanced for-loop is correct.
- HashMap does not guarantee insertion order, so output order may vary.
*/