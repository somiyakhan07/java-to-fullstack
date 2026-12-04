
/*
Q12 — Complete Input Program
File Name: StudentInfoWithTryResources.java

Create a program using BufferedReader and try-with-resources.

- Read student name.
- Read student age.
- Convert age into int.
- Print student information.
- Handle IOException.
- Handle NumberFormatException.
- Print "Program Completed" inside finally.
*/
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class StudentInfoWithTryResources {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter Your Name: ");
            String name = br.readLine();

            System.out.print("Enter Your Age: ");
            int age = Integer.parseInt(br.readLine());

            System.out.println();
            System.out.println("---Student Information---");
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        finally {
            System.out.println("Program Completed");
        }
    }

}

/*
 * output when
 * Enter Your Name: Saniya
 * Enter Your Age: 29
 * 
 * ---Student Information---
 * Name: Saniya
 * Age: 29
 * Program Completed
 * 
 * output when
 * Enter Your Name: Saniya
 * Enter Your Age: sa
 * For input string: "sa"
 * Program Completed
 * 
 * 
 * Explanation:
 * - IOException handles input errors.
 * - NumberFormatException handles invalid integer input.
 * - Try with resources automatically closes BufferedReader.
 * - finally executes after try catch.
 */