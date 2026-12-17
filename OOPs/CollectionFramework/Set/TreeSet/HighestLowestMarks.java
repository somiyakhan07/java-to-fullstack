// Q — Find Highest and Lowest Marks
// Create a TreeSet of Integer.
// Add 6 student marks.
// Print the highest mark using last().
// Print the lowest mark using first().

import java.util.TreeSet;

public class HighestLowestMarks {
    public static void main(String[] args) {
        TreeSet<Integer> marks = new TreeSet<Integer>(); // create TreeSet of Integer

        // add marks in TreeSet
        marks.add(23);
        marks.add(50);
        marks.add(12);
        marks.add(33);
        marks.add(45);
        marks.add(28);

        System.out.println("Highest Marks: " + marks.last()); // last() print highest marks
        System.out.println("Lowest Marks: " + marks.first()); // first() print lowest marks
    }

}

/*
Highest Marks: 50
Lowest Marks: 12
*/
