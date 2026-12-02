/*
Q9 — Read a Name

Use BufferedReader to input a name.

Print the name.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ReadAName {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter Your Name: ");
        String name = br.readLine();

        System.out.println();
        System.out.println("Name: " + name);
    }

}

/*
Enter Your Name: Aliya

Name: Aliya
*/