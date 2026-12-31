// Q3 — Sort Student Names
//
// Create an ArrayList of 5 student names.
// Use Stream API to sort the names alphabetically.
// Print the sorted names.
// Use sorted() and forEach().

import java.util.ArrayList;

public class SortStudentNames {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Neha");
        names.add("Reena");
        names.add("Heena");
        names.add("Mina");
        names.add("Tina");

        names.stream() // Convert ArrayList into Stream
                .sorted() // Sort names alphabetically (A to Z)
                .forEach(n -> System.out.println(n)); // Print sorted names

    }

}

/*
 * O/P-
 * Heena
 * Mina
 * Neha
 * Reena
 * Tina
 */