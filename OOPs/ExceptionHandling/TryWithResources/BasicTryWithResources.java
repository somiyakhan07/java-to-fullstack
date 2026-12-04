/*
Q6 — Basic Try-with-Resources
Create a program using BufferedReader.

- Use try-with-resources to create BufferedReader.
- Read a name from the user.
- Print the name.
- Declare IOException using throws.

Do not close BufferedReader manually.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BasicTryWithResources {
    public static void main(String[] args) throws IOException {

        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in));) {
            System.out.print("Enter Your Name: ");
            String name = br.readLine();

            System.out.println("Name: " + name);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

}
/*
Enter Your Name: aliya
Name: aliya
*/