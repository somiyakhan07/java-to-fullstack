/*
Q7 — Scanner Newline Challenge

Input:
- Age using nextInt()
- Name using nextLine()

Print age and name correctly.

Handle the leftover newline after nextInt().
*/

import java.util.Scanner;

public class ScannerNewLine {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.println();
        System.out.println("---Your Info---");
        System.out.println("Age: " + age);
        System.out.println("Name: " + name);

        sc.close();
    }

}

/*
Enter Your Age: 23
Enter Your Name: Aliya Khan

---Your Info---
Age: 23
Name: Aliya Khan

Explanation:
- nextInt() reads the integer but leaves the newline in the input buffer.
- The extra nextLine() consumes the leftover newline.
- The next nextLine() reads the complete name.
*/