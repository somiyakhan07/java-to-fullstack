/*
Q2 — Finally with Multiple Exceptions

Create a program that:

- Takes two integers.
- Divides the numbers.
- Handles ArithmeticException using catch.
- Prints "Program Completed" inside finally.

Test with a valid number and zero.
*/


import java.util.Scanner;

public class FinallyWithExceptionHandling {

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

        FinallyWithExceptionHandling d = new FinallyWithExceptionHandling();

        try {
            int result = d.div(num1, num2);
            System.out.println(num1 + "/" + num2 + " = " + result);

        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Program Completed");
            sc.close();
        }
    }
}

/*
output:
Enter num1: 10
Enter num2: 0 
Cannot divide by zero
Program Completed
*/