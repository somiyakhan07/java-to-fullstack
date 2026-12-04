/*
Q10 — Exception Handling with Resources
Create a program using BufferedReader and try-with-resources.

- Read two integers.
- Divide the first number by the second.
- Handle ArithmeticException.
- Handle IOException.
- Print "Program Completed" inside finally.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ExceptionHandlingWithTryResources {
    int div(int num1, int num2) {
        return num1 / num2;
    }

    public static void main(String[] args) {

        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter num1: ");
            int num1 = Integer.parseInt(br.readLine());

            System.out.print("Enter num2: ");
            int num2 = Integer.parseInt(br.readLine());

            ExceptionHandlingWithTryResources d = new ExceptionHandlingWithTryResources();
            int result = d.div(num1, num2);

            System.out.println(num1 + "/" + num2 + " = " + result);

        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Program Completed");
        }

    }
}

/*
when output 
Enter num1: 4 
Enter num2: 0
/ by zero
Program Completed


when output
Enter num1: 4
Enter num2: 2
4/2 = 2
Program Completed
*/