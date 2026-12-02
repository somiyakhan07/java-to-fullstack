
/*
Q5 — Marks and Percentage

Input marks of 5 subjects.

Calculate:
- Total marks
- Percentage

Assume each subject is out of 100.
*/

import java.util.Scanner;

public class MarksAndPercentage {

    // Calculate the total marks of five subjects.
    int totalMarks(int maths, int bio, int phy, int chem, int eng) {
        return maths + bio + phy + chem + eng;
    }

    // Each subject is out of 100, so total maximum marks are 500.
    // Percentage = total marks / 500 * 100 = total marks / 5.
    float percentage(int total) {
        return total / 5.0f;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter maths marks: ");
        int maths = sc.nextInt();

        System.out.print("Enter bio marks: ");
        int bio = sc.nextInt();

        System.out.print("Enter phy marks: ");
        int phy = sc.nextInt();

        System.out.print("Enter chem marks: ");
        int chem = sc.nextInt();

        System.out.print("Enter eng marks: ");
        int eng = sc.nextInt();

        MarksAndPercentage s = new MarksAndPercentage();

        int total = s.totalMarks(maths, bio, phy, chem, eng);

        System.out.println();
        System.out.println("--- Student Information ---");
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + s.percentage(total) + "%");

        sc.close();
    }
}

/*
Enter maths marks: 75
Entee bio marks: 95
Enter phy marks: 70
Enter chem marks: 89
Enter eng marks: 95

---Student Info---
Total Marks: 424
Percentage: 84.8
*/