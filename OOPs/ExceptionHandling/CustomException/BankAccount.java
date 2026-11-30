
 // Q2 — Insufficient Balance Exception
 // ============================================================
 //
 // Create a custom exception InsufficientBalanceException.
 // Create a BankAccount class with a balance variable.
 // Create a withdraw() method.
 // If withdrawal amount exceeds balance, throw the custom exception.
 // Otherwise, deduct the amount.
 // Handle the exception using try-catch.

class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class BankAccount {

    private static int balance = 10000;

    // throws declares that this method may throw a custom exception.
    static int withdraw(int amount) throws InsufficientBalanceException {

        // Check for invalid withdrawal amount.
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        // Throw custom exception if amount exceeds balance.
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }

        balance -= amount; // Deduct amount only when withdrawal is valid.
        System.out.println("Amount deducted: " + amount);
        return balance;
    }

    public static void main(String[] args) {

        try {
            int remainingBalance = withdraw(55000);
            System.out.println("Remaining Balance: " + remainingBalance);

        } catch (InsufficientBalanceException e) {
            System.out.println("Exception: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Amount: " + e.getMessage());
        }
    }
}

/*
output when amount = 5000
Amount deducted: 5000
Remaining Balance: 5000


output when amount = 55000
Exception: Insufficient Balance

output when amount = 0
Invalid Amount: Amount must be greater than 0


 */