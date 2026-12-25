import java.util.HashMap;
import java.util.Map;

public class StudentRecords {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>(); // create HashMap

        // Add 5 key-value pairs (roll number -> student name)
        students.put(1, "Neha");
        students.put(2, "Seema");
        students.put(3, "Kajal");
        students.put(4, "Johar");
        students.put(5, "Aryan");

        System.out.println(students.keySet()); // print all keys

        // Iterate through keys and get their corresponding values
        for (int key : students.keySet()) {
            System.out.println(key + " : " + students.get(key)); // print key and value
        }
    }
}

/*
O/P-
[1, 2, 3, 4, 5]
1 : Neha
2 : Seema
3 : Kajal
4 : Johar
5 : Aryan

Explanation:
- put(key, value) adds a key-value pair.
- keySet() returns all keys.
- get(key) returns the value associated with that key.
- HashMap does not guarantee insertion order, so output order may vary.
*/