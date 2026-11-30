// Q1 — Invalid Age Exception
// Create a custom exception InvalidAgeException.
// Create a method to check age.
// If age is below 18, throw the custom exception.
// Otherwise, print "Eligible".
// Handle the exception using try-catch.

class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

public class AgeException {

    // Checks whether the age is valid
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Underage");
        }

        System.out.println("Eligible");
    }

    public static void main(String[] args) {

        int age = 19;

        try {
            // Calling the method that may throw a custom exception
            checkAge(age);
        }
        catch (InvalidAgeException e) {
            // Handles the custom exception
            System.out.println("Exception: " + e.getMessage());
        }
    }
}

/*
Output when age = 19:
Eligible

Output when age = 16:
Exception: Underage

- extends Exception creates a checked custom exception.
- super(message) passes the message to the parent Exception class.
- throws declares that the method may throw an exception.
- throw creates and throws the exception.
- try-catch handles the custom exception.
*/