// Q5 — Count Passing Students
//
// Create an ArrayList of student marks.
// Use Stream API to filter marks greater than or equal to 40.
// Count the number of passing students.
// Use filter() and count().

import java.util.ArrayList;

public class CountPassingStudents {
    public static void main(String[] args) {

        ArrayList<Integer> marks = new ArrayList<>(); // Create ArrayList

        // Add student marks
        marks.add(20);
        marks.add(80);
        marks.add(100);
        marks.add(50);
        marks.add(10);
        marks.add(70);

        long count = marks.stream() // Convert ArrayList into Stream
                .filter(n -> n >= 40) // Select passing marks
                .count(); // Count passing students

        System.out.println("Passing Student: " + count);
    }
}

/*
O/P-
Passing Student: 4

Explanation:
- filter() -> Selects elements based on a condition.
- count() -> Returns the number of matching elements.
- count() returns long.
*/