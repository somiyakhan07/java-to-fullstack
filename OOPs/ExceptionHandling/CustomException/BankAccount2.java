// Q6 — Mixed Custom Exception Challenge
// Create two custom exceptions:
// 1. InvalidAgeException
// 2. InsufficientBalanceException
//
// Create a BankAccount2 class with balance = 5000.
// Create a method to withdraw money.
// If age is below 18, throw InvalidAgeException.
// If withdrawal amount exceeds balance, throw InsufficientBalanceException.
// Otherwise, deduct the amount.
// Handle both exceptions using separate catch blocks.


class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class BankAccount2 {

    static int balance = 5000;

    // Pass exceptions to the calling method using throws.
    static int withdraw(int age, int amount)
            throws InvalidAgeException, InsufficientBalanceException {

        // Throw an exception if the customer is below 18.
        if (age < 18) {
            throw new InvalidAgeException("Underage");
        }

        // Throw an exception if the amount exceeds the balance.
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }

        // Deduct the amount only when both validations pass.
        balance -= amount;

        System.out.println("Amount deducted: " + amount);
        return balance;
    }

    public static void main(String[] args) {

        try {
            int remainingBalance = withdraw(18, 200);

            System.out.println("Withdrawal Successful: " + remainingBalance);
        }

        // Handle the age-related exception.
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

        // Handle the balance-related exception.
        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}

/*
output when age = 18, amount = 200
Amount deducted: 200
Withdraw Suceesful: 4800

output when age = 17, amount = 200
UnderAge

output when age = 18, amount = 20000
Insufficient Balance

*/