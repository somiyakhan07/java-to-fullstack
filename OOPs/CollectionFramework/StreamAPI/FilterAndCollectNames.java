// Q6 — Filter and Collect Names
//
// Create an ArrayList of 6 student names.
// Use Stream API to filter names starting with "A".
// Collect the filtered names into a new List.
// Print the new List.
// Use filter() and collect(Collectors.toList()).

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FilterAndCollectNames {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>(); // Create ArrayList

        // Add 6 student names
        names.add("Alina");
        names.add("Aliya");
        names.add("Tiwari");
        names.add("Anmol");
        names.add("Anita");
        names.add("Heena");

        List<String> filteredName = names.stream() // Convert ArrayList into Stream
                .filter(n -> n.startsWith("A")) // Filter names starting with A
                .collect(Collectors.toList()); // Collect matching names into a new List

        System.out.println(filteredName); // Print filtered names
    }
}

/*
O/P-
[Alina, Aliya, Anmol, Anita] 

Explanation:
- filter() -> Select matching elements.
- collect() -> Collect stream results.
- Collectors.toList() -> Store results in a List.
- Original names ArrayList remains unchanged.
*/