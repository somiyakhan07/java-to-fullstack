// Q8 — Exception Ducking Through Multiple Methods
//
// Create a custom exception InvalidMarksException.
//
// Create a method validateMarks().
// If marks are below 0 or above 100,
// throw InvalidMarksException.
//
// Declare the exception using throws.
//
// Create another method calculateResult()
// that calls validateMarks().
//
// Use throws in calculateResult() to pass the exception
// further to its caller.
//
// Handle the exception using try-catch in main().
//
// Goal:
// Understand how an exception passes through
// multiple methods using throws.


class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

public class MultipleMethods {

    // Validate marks and pass exception to the caller.
    static int validateMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }

        System.out.println("Marks Entered: " + marks);
        return marks;
    }

    // Pass the exception further to the calling method.
    static int calculateResult(int sub1, int sub2, int sub3,
                                int sub4, int sub5)
            throws InvalidMarksException {

        int result = validateMarks(sub1);
        result += validateMarks(sub2);
        result += validateMarks(sub3);
        result += validateMarks(sub4);
        result += validateMarks(sub5);

        System.out.println("Total Marks: " + result);
        return result;
    }

    public static void main(String[] args) {
        try {
            calculateResult(25, 50, 60, 20, 35);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}

/*
Marks Entered: 25
Marks Entered: 50
Marks Entered: 60
Marks Entered: 20
Marks Entered: 35
Total Marks: 190


ouput when sub1 = 101
Marks must be between 0 and 100
 */