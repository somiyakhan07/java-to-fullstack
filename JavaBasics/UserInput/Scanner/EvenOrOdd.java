/*
Q4 — Even or Odd

Input an integer using Scanner.

Check whether the number is even or odd.
*/

import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        System.out.println();
        System.out.println("---Check Odd or Even---");
        if(num == 0){
            System.out.println(num + " is Zero");
        } else if (num % 2 != 0){
            System.out.println(num + " is Odd");
        } else {
            System.out.println(num + " is Even");
        }

        sc.close();
    }
    
}

/*
Enter a Number: 7

---Check Odd or Even---
7 is Odd
*/