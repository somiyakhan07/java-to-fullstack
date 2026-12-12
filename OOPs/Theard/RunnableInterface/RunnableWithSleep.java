// Q — Runnable with Sleep
// Create a class MyThread that implements Runnable.
// Print numbers from 1 to 5.
// Add Thread.sleep(500) inside the loop.
// Handle InterruptedException.

class MyThread implements Runnable { // Implement Runnable interface
    public void run() { // Task executed by the thread
        for (int i = 1; i < 6; i++) { // Loop from 1 to 5
            System.out.println(i); // Print number

            try {
                Thread.sleep(500); // Pause current thread for 500 milliseconds
            } catch (InterruptedException e) {
                System.out.println(e.getMessage()); // Handle interruption
            }
        }
    }
}

public class RunnableWithSleep {
    public static void main(String[] args) {
        MyThread obj = new MyThread(); // Create Runnable object
        Thread t1 = new Thread(obj); // Pass Runnable object to Thread
        t1.start(); // Start new thread
    }
}

/*
O/P-
1
2
3
4
5

Explanation:
- Thread.sleep(500) pauses the current thread for 500 milliseconds (half a second).
- sleep() throws InterruptedException, so it must be handled or declared using throws.
- The thread resumes after the sleep period, if it isn't interrupted.
*/