
/*
Q8 — Mixed Input Challenge

Input:
- Name
- Age
- Salary
- Is employee permanent? (boolean)

Print all details using Scanner.
*/

import java.util.Scanner;

public class MixedInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine(); // Consume leftover newline.

        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();
        sc.nextLine(); // Consume leftover newline.

        System.out.print("Are you a permanent employee? (true/false): ");
        boolean isPermanent = sc.nextBoolean();

        System.out.println();
        System.out.println("--- Your Info ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Permanent Employee: " + isPermanent);

        sc.close();
    }
}

/*
Enter your name: Aliya
Enter your age: 23
Enter your salary: 500000
Are you a permanent employee? (true/false): true

--- Your Info ---
Name: Aliya
Age: 23
Salary: 500000.0
Permanent Employee: true
*/