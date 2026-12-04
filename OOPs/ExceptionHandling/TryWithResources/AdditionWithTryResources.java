/*

Q8 — Read Two Numbers
Use BufferedReader with try-with-resources.

- Input two numbers.
- Convert both into integers.
- Calculate and print their sum.
- Use a separate method for addition.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class AdditionWithTryResources {
    int add(int num1, int num2) {
        return num1 + num2;
    }

    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter num1: ");
            int num1 = Integer.parseInt(br.readLine());

            System.out.print("Enter num2: ");
            int num2 = Integer.parseInt(br.readLine());

            AdditionWithTryResources a = new AdditionWithTryResources();
            int sum = a.add(num1, num2);

            System.out.println(num1 + "+" + num2 + " = " + sum);
        }

    }

}

/*
Enter num1: 4
Enter num2: 4
4+4 = 8
*/