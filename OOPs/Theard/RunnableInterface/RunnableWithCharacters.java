// Q — Runnable with Characters
// Create a class MyThread that implements Runnable.
// Print letters from A to E.
// Start the thread.

class MyThread implements Runnable { // Implement Runnable interface
    public void run() { // Task of the thread
        for (char i = 'A'; i < 'F'; i++) { // Loop from A to E
            System.out.println(i); // Print characters
        }
    }
}

public class RunnableWithCharacters { // Main class
    public static void main(String[] args) { // Main method
        MyThread obj = new MyThread(); // Create Runnable object

        Thread t1 = new Thread(obj); // Pass Runnable object to Thread
        t1.start(); // Start the thread
    }
}

/*
A
B
C
D
E
*/