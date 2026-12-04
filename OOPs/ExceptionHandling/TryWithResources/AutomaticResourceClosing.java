/*
Program 1 in TryWithFinally/ManualResourceClosing.java
Program 2:
- Use BufferedReader with try-with-resources.
- Do not close it manually.

Observe the difference.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class AutomaticResourceClosing {
    int sub(int num1, int num2) {
        return num1 - num2;
    }

    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter Num1: ");
            int num1 = Integer.parseInt(br.readLine());

            System.out.print("Enter Num2: ");
            int num2 = Integer.parseInt(br.readLine());

            AutomaticResourceClosing s = new AutomaticResourceClosing();
            int result = s.sub(num1, num2);
            System.out.println(num1 + "-" + num2 + " = " + result);
        }
    }

}

/*
Enter Num1: 2
Enter Num2: 2
2-2 = 0
*/