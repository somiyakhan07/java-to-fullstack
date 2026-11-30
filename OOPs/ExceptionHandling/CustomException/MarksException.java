// Q3 — Invalid Marks Exception
// Create a custom exception InvalidMarksException.
// Create a method to validate marks.
// If marks are below 0 or above 100, throw the custom exception.
// Otherwise, print "Valid Marks".
// Handle the exception using try-catch.

import javax.naming.LimitExceededException;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

public class MarksException {

    private static int studentMarks = 0;

    static void checkMarks(int marks) throws InvalidMarksException {

        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }

        System.out.println("Valid Marks");
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        try {
            checkMarks(105);

        } catch (InvalidMarksException e) {
            System.out.println("Invalid Marks: " + e.getMessage());
        }
    }

}

/*
output when marks = 20
Valid Marks
Marks: 20

output when marks = 105
Invalid Marks: Marks must be between 0 and 100
*/