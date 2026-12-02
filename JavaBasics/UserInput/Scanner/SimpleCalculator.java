/*
Q2 — Simple Calculator

Input two numbers using Scanner.

Perform:
- Addition
- Subtraction
- Multiplication
- Division

Print all results.
*/

import java.util.Scanner;

public class SimpleCalculator {
    int add(int num1, int num2) {
        return num1 + num2;
    }

    int sub(int num1, int num2) {
        return num1 - num2;
    }

    int mul(int num1, int num2) {
        return num1 * num2;
    }

    float div(float num1, float num2) {
        return (float) num1 / num2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num 1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter num2: ");
        int num2 = sc.nextInt();


        System.out.println();
        System.out.println("---Calculation---");
        SimpleCalculator calc = new SimpleCalculator();
        System.out.println("Addition: " + calc.add(num1, num2));
        System.out.println("Subtraction: " + calc.sub(num1, num2));
        System.out.println("Multiplication: " + calc.mul(num1, num2));

        if (num2 == 0) {
            System.out.println("Cannot divide by zero");
        } else {
            System.out.println("Division: " + calc.div(num1, num2));
        }

        sc.close();
    }
}

/*
Enter num 1: 4
Enter num2: 2

---Calculation---
Addition: 6
Subtraction: 2
Multiplication: 8
Division: 2.0
*/