
// Q4 — Invalid Password Exception
// ============================================================
//
// Create a custom exception InvalidPasswordException.
// Create a method to validate a password.
// If password length is less than 8, throw the custom exception.
// Otherwise, print "Password Accepted".
// Handle the exception using try-catch.

class InvalidPasswordException extends Exception {

    public InvalidPasswordException(String message) {
        super(message);
    }
}

public class PasswordException {

    static String setPassword(String pass) throws InvalidPasswordException {

        // Throw exception if password length is less than 8.
        if (pass.length() < 8) {
            throw new InvalidPasswordException("Password must contain at least 8 characters");
        }

        System.out.println("Password Accepted");
        return pass;
    }

    public static void main(String[] args) {

        try {
            setPassword("1234567");

        } catch (InvalidPasswordException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}

/*
ouput when pass = 12345678
Password Accepted

ouput when pass = 1234567
Exception: Password must contain at least 8 characters
*/
