// Q4 — Basic Thread Sleep
// Create a class MyThread that extends Thread.
// Print numbers from 1 to 5 inside run().
// Use Thread.sleep(1000) inside the loop.
// Handle InterruptedException.
// Observe the delay between numbers.

class MyThread extends Thread { // Create Thread class
    public void run() { // Task of the thread
        for (int i = 1; i <= 5; i++) { // Loop from 1 to 5
            System.out.println(i); // Print number

            try { // Handle InterruptedException
                Thread.sleep(1000); // Pause thread for 1 second
            } catch (InterruptedException e) {
                System.out.println(e.getMessage()); // Print exception message
            }
        }
    }
}

public class BasicThreadSleep {
    public static void main(String[] args) {
        MyThread t = new MyThread(); // Create thread object
        t.start(); // Start the thread
    }
}

/*
1
2
3
4
5

Explanationa:
- Thread.sleep(1000) – Pauses the current thread for 1 second.
- try-catch – Handles InterruptedException.
- The loop prints numbers from 1 to 5 with a delay.
*/