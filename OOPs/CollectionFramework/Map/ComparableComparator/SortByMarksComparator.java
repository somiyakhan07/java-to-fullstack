// Q3 — Comparator: Sort by Marks
//
// Create a Student class with name and marks.
// Create an ArrayList of 5 students.
// Use Comparator to sort students by marks in descending order.
// Print the sorted student records.

// Q3 — Comparator: Sort by Marks

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student { // Stores student details
    String name;
    int marks;

    public Student(String name, int marks) { // Constructor
        this.name = name;
        this.marks = marks;
    }

    public String toString() { // Displays student details
        return "[name = " + name + " : marks = " + marks + "]";
    }
}

public class SortByMarksComparator {
    public static void main(String[] args) {

        List<Student> studs = new ArrayList<>(); // Create Student list

        studs.add(new Student("Ankita", 100));
        studs.add(new Student("Ananya", 90));
        studs.add(new Student("Sara", 95));
        studs.add(new Student("Tara", 87));
        studs.add(new Student("Katrina", 79));

        // Comparator defines custom sorting order
        Comparator<Student> com = new Comparator<Student>() {

            public int compare(Student i, Student j) {
                return Integer.compare(j.marks, i.marks); // Descending order
            }
        };

        Collections.sort(studs, com); // Sort using Comparator

        for (Student s : studs) {
            System.out.println(s);
        }
    }
}

/*
O/P-
[name = Ankita : marks = 100]
[name = Sara : marks = 95]
[name = Ananya : marks = 90]
[name = Tara : marks = 87]
[name = Katrina : marks = 79]


Explanation:
1. Comparator<Student> defines custom sorting logic separately from Student class.
2. compare() compares two students using their marks.
3. Integer.compare(j.marks, i.marks) sorts marks in descending order.
4. Collections.sort(studs, com) sorts the ArrayList using Comparator.

*/