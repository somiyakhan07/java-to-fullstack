// Q3 — Remove an Entry
// Create a HashMap<Integer, String>.
// Add 5 employee IDs and names.
// Remove one employee using remove().
// Print the updated Map.

import java.util.HashMap;

public class RemoveEntry {
    public static void main(String[] args) {
        HashMap<Integer, String> employee = new HashMap<>(); // create HashMap

        // Add 5 employee IDs and names
        employee.put(101, "Neha");
        employee.put(102, "Seema");
        employee.put(103, "Kajal");
        employee.put(104, "Johar");
        employee.put(105, "Aryan");

        // Print original employee records
        for (int employeeId : employee.keySet()) {
            System.out.println(employeeId + " : " + employee.get(employeeId));
        }

        System.out.println();

        employee.remove(105); // remove employee using key

        System.out.println("Updated List");

        // Print updated employee records
        for (int employeeId : employee.keySet()) {
            System.out.println(employeeId + " : " + employee.get(employeeId));
        }
    }
}

/*O/P-
101 : Neha
102 : Seema
103 : Kajal
104 : Johar
105 : Aryan

Updated List
101 : Neha
102 : Seema
103 : Kajal
104 : Johar

Explanation:
- remove(105) removes the entry whose key is 105.
- Both the key and its associated value are removed.
- Your approach of printing before and after removal is correct.


Initially all 5 employees are printed.
After removal, only 4 remain. 
The order may vary because HashMap does not guarantee insertion order.
*/