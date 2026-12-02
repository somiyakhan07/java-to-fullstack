
/*
Q10 — Read and Convert Integer

Use BufferedReader to input an integer as String.

Convert it into int using Integer.parseInt().

Print the number and its square.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ReadAndConvertInteger {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        System.out.print("Enter a number: ");
        String num = br.readLine();

        // Convert the String input into an integer.
        int num1 = Integer.parseInt(num);

        // Calculate the square of the number.
        int sqr = num1 * num1;

        System.out.println();
        System.out.println("Number: " + num1);
        System.out.println("Square: " + sqr);
    }
}

/*
Enter a number: 2

Number: 2
Square: 4
*/