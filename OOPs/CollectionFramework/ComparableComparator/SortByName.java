// Q4 — Comparator: Sort by Name
//
// Create a Student class with name and age.
// Create an ArrayList of 5 students.
// Use Comparator to sort students alphabetically by name.
// Print the sorted student records.

// Q4 — Comparator: Sort by Name

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student { // Stores student details
    String name;
    int age;

    public Student(String name, int age) { // Constructor
        this.name = name;
        this.age = age;
    }

    public String toString() { // Displays student details
        return "[Name = " + name + " : Age = " + age + "]";
    }
}

public class SortByName {
    public static void main(String[] args) {

        List<Student> studs = new ArrayList<>(); // Create Student list

        studs.add(new Student("Ankita", 19));
        studs.add(new Student("Ananya", 18));
        studs.add(new Student("Sara", 21));
        studs.add(new Student("Tara", 17));
        studs.add(new Student("Katrina", 20));

        // Comparator defines custom sorting by name
        Comparator<Student> com = new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return s1.name.compareTo(s2.name); // Alphabetical order (A to Z)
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
[Name = Ananya : Age = 18]
[Name = Ankita : Age = 19]
[Name = Katrina : Age = 20]
[Name = Sara : Age = 21]
[Name = Tara : Age = 17]


Explanation:
1. Comparator<Student> defines custom sorting logic separately from Student class.
2. compare() compares two students using their names.
3. String compareTo() sorts names alphabetically (A to Z).
4. Collections.sort(studs, com) sorts the ArrayList using Comparator.

*/