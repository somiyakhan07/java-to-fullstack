package HashSet;
// Q — Remove Elements
// Create a HashSet of String.
// Add 5 names.
// Remove one name.
// Print the updated Set.

import java.util.HashSet;
import java.util.Set;

public class RemoveElements {
    public static void main(String[] args) {

        Set<String> names = new HashSet<String>(); // create HashSet

        names.add("Shena"); // add names
        names.add("Abhay");
        names.add("Jonny");
        names.add("Alina");
        names.add("Kiran");

        System.out.println(names); // print original Set

        names.remove("Kiran"); // remove Kiran

        System.out.println();
        System.out.println("Removed Kiran");
        System.out.println(names); // print updated Set
    }
}

/*
O/P (possible):

[Shena, Jonny, Kiran, Alina, Abhay]

Removed Kiran
[Shena, Jonny, Alina, Abhay]

Explanation:
- remove(value) removes the specified element.
- HashSet does not guarantee insertion order, so output order may vary.
*/