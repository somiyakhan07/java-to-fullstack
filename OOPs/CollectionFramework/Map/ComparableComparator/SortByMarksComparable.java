// Q2 — Comparable: Sort by Marks
//
// Create a Student class with name and marks.
// Implement Comparable<Student>.
// Override compareTo() to sort students by marks in ascending order.
// Create an ArrayList of 5 students.
// Sort the students using Collections.sort().
// Print the sorted student records.

// Q2 — Comparable: Sort by Marks

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student> { // Defines natural sorting order
    String name;
    int marks;

    public Student(String name, int marks) { // Constructor
        this.name = name;
        this.marks = marks;
    }

    public String toString() { // Displays student details
        return "[name = " + name + " : marks = " + marks + "]";
    }

    public int compareTo(Student that) { // Compares students by marks
        return Integer.compare(this.marks, that.marks); // Ascending order
    }
}

public class SortByMarksComparable {
    public static void main(String[] args) {

        List<Student> studs = new ArrayList<>(); // Create Student list

        studs.add(new Student("Ankita", 100));
        studs.add(new Student("Ananya", 90));
        studs.add(new Student("Sara", 95));
        studs.add(new Student("Tara", 87));
        studs.add(new Student("Katrina", 79));

        Collections.sort(studs); // Uses compareTo() for sorting

        for (Student s : studs) {
            System.out.println(s);
        }
    }
}
/*
O/P-
[name = Katrina : marks =79]
[name = Tara : marks =87]
[name = Ananya : marks =90]
[name = Sara : marks =95]
[name = Ankita : marks =100]
*/