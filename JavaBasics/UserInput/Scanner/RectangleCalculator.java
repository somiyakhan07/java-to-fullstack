/*
Q3 — Rectangle Calculator

Input length and width.

Calculate and print:
- Area
- Perimeter
*/

import java.util.Scanner;

public class RectangleCalculator {

    int area(int length, int width) {
        return length * width;
    }

    int perimeter(int length, int width) {
        return 2 * (length + width);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Length: ");
        int length = sc.nextInt();

        System.out.print("Enter Width: ");
        int width = sc.nextInt();

        RectangleCalculator r = new RectangleCalculator();
        System.out.println();
        System.out.println("---Rectangle Information----");
        System.out.println("Area: " + r.area(length, width));
        System.out.println("Perimeter: " + r.perimeter(length, width));

        sc.close();
    }

}

/*
Enter Length: 10
Enter Width: 5

---Rectangle Information----
Area: 50
Perimeter: 30
*/