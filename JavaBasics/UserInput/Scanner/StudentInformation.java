/*
Q1 — Student Information

Use Scanner to input:
- Student name
- Age
- Marks

Print all information.
*/


import java.util.Scanner;

public class StudentInformation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        System.out.println();
        System.out.println("--- Student Information ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);

        sc.close();
    }
}

/*
Enter your name: Aliya
Enter your age: 23
Enter your marks: 99

--- Student Information ---
Name: Aliya
Age: 23
Marks: 99
*/