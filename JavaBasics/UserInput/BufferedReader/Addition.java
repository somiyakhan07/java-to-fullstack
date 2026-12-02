
/*
Q11 — Simple Addition

Input two numbers using BufferedReader.

Convert both inputs into integers.

Calculate and print their sum.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Addition {

    int add(int num1, int num2) {
        return num1 + num2;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        System.out.print("Enter num1: ");
        String input1 = br.readLine();
        int num1 = Integer.parseInt(input1);

        System.out.print("Enter num2: ");
        String input2 = br.readLine();
        int num2 = Integer.parseInt(input2);

        Addition a = new Addition();
        int sum = a.add(num1, num2);

        System.out.println();
        System.out.println("Addition: " + sum);
    }
}

/*
Enter num1: 4
Enter num2: 4

Addition: 8
*/