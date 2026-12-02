/*
Q6 — next() vs nextLine()

Input:
- First name using next()
- Full address using nextLine()

Print both values.

Observe the difference between next() and nextLine().
*/

import java.util.Scanner;

public class nextVsnextLineDifference {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        String name = sc.next();

        // Consume the leftover newline after next().
        sc.nextLine();

        System.out.print("Enter your address: ");
        String address = sc.nextLine();

        System.out.println();
        System.out.println("--- Your Info ---");
        System.out.println("First Name: " + name);
        System.out.println("Address: " + address);

        sc.close();
    }
}


/*
Output:

Enter your first name: Aliya
Enter your address: Marol, andheri east, mumbai 59

--- Your Info ---
First Name: Aliya
Address: Marol, andheri east, mumbai 59



Explaination-
- next() reads only one word.
- nextLine() reads the complete line, including spaces.
- After next(), the newline remains in the input buffer.
- An extra nextLine() consumes the leftover newline before reading the address.
*/