/*
Q3 — Finally with Return

Create a method that:

- Contains a try block with a return statement.
- Contains a finally block.
- Print a message inside finally.

Observe whether finally executes before the method returns.
*/

import java.util.Scanner;

public class FinallyWithReturn {

    int add(int num1, int num2) {
        try {
            return num1 + num2;
        } finally {
            System.out.println("inside finally");

        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter num1: ");
        int num1 = sc.nextInt();

        System.out.print("Enter num2: ");
        int num2 = sc.nextInt();

        FinallyWithReturn a = new FinallyWithReturn();
        int result = a.add(num1, num2);
        System.out.println(num1 + "+" + num2 + " = " + result);

        sc.close();

    }

}

/*
Enter num1: 4
Enter num2: 4
inside finally
4+4 = 8
*/