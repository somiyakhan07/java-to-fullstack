// Q1 — Comparable: Sort by Roll Number
//
// Create a Student class with roll number and name.
// Implement Comparable<Student>.
// Override compareTo() to sort students by roll number.
// Create an ArrayList of 5 students.
// Sort the students using Collections.sort().
// Print the sorted student records.

// Q1 — Comparable: Sort by Roll Number

import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> { // Defines natural sorting order

    int rollno;
    String name;

    public Student(int rollno, String name) { // Constructor
        this.rollno = rollno;
        this.name = name;
    }

    public String toString() { // Converts student details into String
        return "Student [rollno = " + rollno + ", name = " + name + "]";
    }

    public int compareTo(Student that) { // Sort students by roll number
        return Integer.compare(this.rollno, that.rollno); // Ascending order
    }
}

public class SortByRollNumber {
    public static void main(String[] args) {

        ArrayList<Student> studs = new ArrayList<>(); // Create Student list

        studs.add(new Student(1, "Ali"));
        studs.add(new Student(2, "Anand"));
        studs.add(new Student(3, "Aliya"));
        studs.add(new Student(4, "Alina"));
        studs.add(new Student(5, "Amol"));

        Collections.sort(studs); // Uses compareTo() for sorting

        for (Student s : studs) {
            System.out.println(s);
        }
    }
}

/*
O/P-
Student [rollno = 1, name = Ali]
Student [rollno = 2, name = Anand]
Student [rollno = 3, name = Aliya]
Student [rollno = 4, name = Alina]
Student [rollno = 5, name = Amol]

/*
Explanation:
1. Comparable<Student> is implemented to define the natural sorting order of Student objects.
2. compareTo() compares students using their roll numbers.
3. Integer.compare() sorts roll numbers in ascending order.
4. Collections.sort() automatically calls compareTo() to sort the ArrayList.
5. toString() displays student details when printing objects.
*/
