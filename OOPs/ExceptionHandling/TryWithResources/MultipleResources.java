/*
Q9 — Multiple Resources
Use try-with-resources to create:

- BufferedReader
- InputStreamReader

Read a name and print it.

Observe how both resources are closed automatically.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class MultipleResources {
    public static void main(String[] args) throws IOException {

        try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
            System.out.print("Enter Your Name: ");
            String name = br.readLine();

            System.out.println("Name: " + name);
        }
        
    }
    
}

/*
Enter Your Name: Aliya
Name: Aliya
*/