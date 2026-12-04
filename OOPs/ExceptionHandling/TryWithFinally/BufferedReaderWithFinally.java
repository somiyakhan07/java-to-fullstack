/*
Q5 — Resource Closing using Finally
Create a program using BufferedReader.

- Read a name from the user.
- Print the name.
- Close BufferedReader inside finally.
- Handle IOException.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BufferedReaderWithFinally {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try {
            System.out.print("Enter Your Name: ");
            String name = br.readLine();

            System.out.println("Name: " + name);

        } catch (IOException e) {
            System.out.println(e.getMessage());

        } finally {
            try {
                br.close();
            } catch (IOException e) {
                System.out.println("Error closing BufferedReader");
            }
        }
    }
}

/*
 * Enter Your Name: Abhay
 * Name: Abhay
 */