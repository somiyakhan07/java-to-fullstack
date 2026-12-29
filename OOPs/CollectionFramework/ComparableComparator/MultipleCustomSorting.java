// Q5 — Comparator: Multiple Custom Sorting
//
// Create a Student class with name, age and marks.
// Create an ArrayList of 5 students.
//
// First, sort students by age in ascending order.
// Then, sort students by marks in descending order.
//
// Use Comparator for both sorting operations.
// Print both sorted results.

// Q5 — Comparator: Multiple Custom Sorting

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student { // Stores student details
    String name;
    int age;
    int marks;

    public Student(String name, int age, int marks) { // Constructor
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    public String toString() { // Displays student details
        return "[Name = " + name + " : Age = " + age + " : Marks = " + marks + "]";
    }
}

public class MultipleCustomSorting {
    public static void main(String[] args) {

        List<Student> studs = new ArrayList<>(); // Create Student list

        studs.add(new Student("Ankita", 19, 100));
        studs.add(new Student("Ananya", 18, 97));
        studs.add(new Student("Sara", 21, 34));
        studs.add(new Student("Tara", 17, 78));
        studs.add(new Student("Katrina", 20, 79));

        // Comparator for age in ascending order
        Comparator<Student> com1 = new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return Integer.compare(s1.age, s2.age);
            }
        };

        // Comparator for marks in descending order
        Comparator<Student> com2 = new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return Integer.compare(s2.marks, s1.marks);
            }
        };

        Collections.sort(studs, com1); // Sort by age
        System.out.println("Sorted by age in Ascending Order");

        for (Student s : studs) {
            System.out.println(s);
        }

        System.out.println();

        Collections.sort(studs, com2); // Sort by marks
        System.out.println("Sorted by marks in Descending Order");

        for (Student s : studs) {
            System.out.println(s);
        }
    }
}

/*
O/P-
Sorted by age in Ascending Order
[Name = Tara : Age = 17 : Marks = 78]
[Name = Ananya : Age = 18 : Marks = 97]
[Name = Ankita : Age = 19 : Marks = 100]
[Name = Katrina : Age = 20 : Marks = 79]
[Name = Sara : Age = 21 : Marks = 34]

Sorted by marks in Desending Order
[Name = Ankita : Age = 19 : Marks = 100]
[Name = Ananya : Age = 18 : Marks = 97]
[Name = Katrina : Age = 20 : Marks = 79]
[Name = Tara : Age = 17 : Marks = 78]
[Name = Sara : Age = 21 : Marks = 34]


Explanation:
1. Two separate Comparators are created for different sorting orders.
2. com1 compares students by age in ascending order.
3. com2 compares students by marks in descending order.
4. Collections.sort() sorts the same ArrayList using the given Comparator.
5. The original list gets reordered after each sorting operation.

*/
