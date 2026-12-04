/*
Q7 — Read and Convert Integer
Use BufferedReader with try-with-resources.

- Input a number as String.
- Convert it into int using Integer.parseInt().
- Print the number and its square.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ReadIntegerWithTryResources {
    public static void main(String[] args) throws IOException {

        try (BufferedReader n = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter a number: ");
            String input = n.readLine();
            int num1 = Integer.parseInt(input);

            System.out.println();
            System.out.println("Number: " + num1);
            System.out.println("Square: " + num1 * num1);

        }
    }

}

/*
Enter a number: 4

Number: 4
Square: 16
*/