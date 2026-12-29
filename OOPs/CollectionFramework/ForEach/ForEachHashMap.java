// Q4 — forEach with HashMap
//
// Create a HashMap<String, Integer>.
// Add 5 student names as keys and their marks as values.
// Use forEach() with two parameters (key and value).
// Print each student's name and marks.

// Q4 — forEach with HashMap

import java.util.HashMap;

public class ForEachHashMap {
    public static void main(String[] args) {

        HashMap<String, Integer> studs = new HashMap<>(); // Create HashMap

        // Add student names as keys and marks as values
        studs.put("Mina", 1);
        studs.put("Tina", 2);
        studs.put("Lina", 3);
        studs.put("Sina", 4);
        studs.put("Rina", 5);

        studs.forEach((s, n) -> System.out.println(s + " : " + n)); // Print each key-value pair
    }
}

/*
O/P-
Lina : 3
Mina : 1
Rina : 5
Sina : 4
Tina : 2

Explanation:
1. HashMap stores student names as keys and marks as values.
2. forEach() accepts two parameters: key and value.
3. Lambda expression (s, n) represents each key-value pair.
4. System.out.println() prints each student's name and marks.
5. HashMap does not guarantee insertion order.
*/