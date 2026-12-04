/*
Q4 — Finally without Catch
Create a program using:

- try block
- finally block

Do not use catch.

Print a message inside try and finally.
Observe the execution.
*/

public class FinallyWithoutCatch {
    void message() {
        try {
            System.out.println("Inside try");
        } finally {
            System.out.println("Inside Finally");
        }
    }

    public static void main(String[] args) {
        FinallyWithoutCatch m = new FinallyWithoutCatch();
        m.message();

    }

}

/*output
Inside try
Inside Finally
*/