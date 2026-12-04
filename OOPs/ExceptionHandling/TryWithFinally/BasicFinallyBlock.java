/*
Q1 — Basic Finally Block

Create a program using try-catch-finally.

- Declare two integer variables.
- Divide the first number by the second.
- Handle ArithmeticException.
- Print "Finally Block Executed" inside finally.
*/

import java.util.Scanner;

public class BasicFinallyBlock {

    int div(int num1, int num2) {
        if (num2 == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        } else {
            return num1 / num2;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter num1: ");
        int num1 = sc.nextInt();

        System.out.print("Enter num2: ");
        int num2 = sc.nextInt();

        BasicFinallyBlock d = new BasicFinallyBlock();

        try {
            int result = d.div(num1, num2);
            System.out.println(num1 + "/" + num2 + " = " + result);

        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Finally Block Executed");
            sc.close();
        }
    }
}

/*
output when
Enter num1: 4
Enter num2: 2
4/2 = 2
Finally Block Executed


output when
Enter num1: 4
Enter num2: 0
Cannot divide by zero
Finally Block Executed
*/