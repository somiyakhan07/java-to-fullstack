// Create a LinkedHashMap<Integer, String>.
// Add 5 student roll numbers and names.
// Print the Map.
// Observe whether entries maintain insertion order.
// Update one existing student's name.
// Print the Map again and observe the order.

import java.util.LinkedHashMap;

public class MaintainInsertionOrder {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> students = new LinkedHashMap<>(); // maintains insertion order

        // Add 5 key-value pairs (roll number -> student name)
        students.put(1, "Neha");
        students.put(2, "Seema");
        students.put(3, "Kajal");
        students.put(4, "Johar");
        students.put(5, "Aryan");

        // Print entries in insertion order
        for (int rollno : students.keySet()) {
            System.out.println(rollno + " : " + students.get(rollno));
        }

        students.put(2, "Raj"); // update existing value without changing insertion order

        System.out.println("\nUpdated List");

        // Print updated entries in the same insertion order
        for (int rollno : students.keySet()) {
            System.out.println(rollno + " : " + students.get(rollno));
        }
    }
}

/*
O/P-
1 : Neha
2 : Seema
3 : Kajal
4 : Johar
5 : Aryan

Updated List
1 : Neha
2 : Raj
3 : Kajal
4 : Johar
5 : Aryan

Explanation:
- LinkedHashMap maintains insertion order.
- put(2, "Raj") updates the existing value.
- Updating an existing key does not move it to the end.
- Updating an existing key changes its value but does not change its position.
- Unlike HashMap, LinkedHashMap preserves the order in which entries are added.
*/