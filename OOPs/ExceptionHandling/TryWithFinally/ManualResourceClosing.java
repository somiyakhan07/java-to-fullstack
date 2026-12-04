/*

Program 1 
and Program 2 in TryWithResources/

- Use BufferedReader.
- Close it manually inside finally.
 */

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ManualResourceClosing {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            System.out.print("Enter Your Name: ");
            String name = br.readLine();
            System.out.println("Name: " + name);
        } finally {
            br.close();
        }
    }

}

/*
Enter Your Name: Sana
Name: Sana

Explanation:
Resource is created outside try.
Input operation is performed inside try.
finally closes the resource.
br.close() can throw IOException, which is declared using throws IOException.
*/