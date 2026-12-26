// Create a TreeMap<Integer, String>.
// Add keys: 10, 20, 30, 40, 50.
// Use higherKey(30) to get the next higher key.
// Use lowerKey(30) to get the next lower key.
// Print both results.
// Print the Map in descending order using descendingMap().

import java.util.TreeMap;

public class HigherAndLowerKeys {
    public static void main(String[] args) {
        TreeMap<Integer, String> subjects = new TreeMap<>(); // stores keys in sorted order

        // Add key-value pairs
        subjects.put(10, "Maths");
        subjects.put(20, "Chem");
        subjects.put(30, "Bio");
        subjects.put(40, "Phy");
        subjects.put(50, "Eng");

        System.out.println("Higher Key: " + subjects.higherKey(30)); 
        System.out.println("Lower Key: " + subjects.lowerKey(30)); 

        System.out.println();

        System.out.println("Descending Map: " + subjects.descendingMap()); // print entries in reverse key order
    }
}

/*
O/P-

Higher Key: 40
Lower Key: 20

Descending Map: {50=Eng, 40=Phy, 30=Bio, 20=Chem, 10=Maths}

*/