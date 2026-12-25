// Q4 — Search Key and Value
// Create a HashMap<String, Integer>.
// Add 5 subjects and their marks.
// Check whether a particular subject exists using containsKey().
// Check whether a particular mark exists using containsValue().
// Print both results.

import java.util.HashMap;

public class SearchKeyValue {
    public static void main(String[] args) {
        HashMap<String, Integer> subject = new HashMap<>(); // create HashMap

        // Add 5 subjects and their marks
        subject.put("Maths", 50);
        subject.put("Bio", 50);
        subject.put("Chem", 47);
        subject.put("Phy", 45);
        subject.put("Eng", 49);

        // Check whether a key exists
        System.out.println("Contains Chem: " + subject.containsKey("Chem"));

        // Check whether a value exists
        System.out.println("Contains 47 marks: " + subject.containsValue(47));
    }
}

/*
O/P-
Contains Chem: true
Contains 47 marks: true

Explanation:
- containsKey("Chem") checks whether the subject exists as a key.
- containsValue(47) checks whether 47 exists as a value.
- Both methods return true or false.
- Even if multiple subjects have the same marks, their keys remain unique.
*/