// Q7 — Basic Exception Ducking
//
// Create a method checkAge() that checks a student's age.
//
// If age is below 18, throw InvalidAgeException.
// Declare the exception using throws.
//
// Call checkAge() from main().
// Handle the exception using try-catch in main().
//
// Goal:
// Pass the exception from one method to its caller
// using throws

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class BasicExceptionDucking {
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Underage");
        }
        System.out.println("Age: " + age);
        System.out.println("Adult");
    }

    public static void main(String[] args) {
        try {
            checkAge(17);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }

}

/*
output when age = 17
Underage
 */