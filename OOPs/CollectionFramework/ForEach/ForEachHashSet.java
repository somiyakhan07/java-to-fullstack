// Q2 — forEach with HashSet
//
// Create a HashSet of 5 city names.
// Use forEach() to print each city.
// Remember: HashSet does not guarantee insertion order.

// Q2 — forEach with HashSet

import java.util.HashSet;
import java.util.Set;

public class ForEachHashSet {

    public static void main(String[] args) {

        Set<String> city = new HashSet<>(); // Create HashSet of String

        // Add 5 city names
        city.add("Mumbai");
        city.add("Pune");
        city.add("Osmanabad");
        city.add("Chennai");
        city.add("Hyderabad");

        city.forEach(cities -> System.out.println(cities)); // Print each city using forEach()
    }
}

/*
O/P-
Osmanabad
Chennai
Pune
Mumbai
Hyderabad

Explanation:
1. HashSet stores unique city names and does not guarantee insertion order.
2. forEach() visits each city one by one.
3. Lambda expression (cities ->) represents each city.
4. System.out.println() prints each city name.

 */