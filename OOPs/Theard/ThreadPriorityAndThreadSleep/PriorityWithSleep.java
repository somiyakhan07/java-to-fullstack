// Q6 — Thread Priority with Sleep
// Create two thread classes.
// First thread prints "High Priority Thread" 5 times.
// Second thread prints "Low Priority Thread" 5 times.
// Set their priorities to 8 and 3.
// Add Thread.sleep(500) inside both run() methods.
// Start both threads.
// Observe their execution order.

class ThreadOne extends Thread { // High priority thread
    public void run() { // Task of first thread
        for (int i = 1; i <= 5; i++) {
            System.out.println("High Priority Thread");

            try {
                Thread.sleep(500); // Pause for 500 milliseconds
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

class ThreadTwo extends Thread { // Low priority thread
    public void run() { // Task of second thread
        for (int i = 1; i <= 5; i++) {
            System.out.println("Low Priority Thread");

            try {
                Thread.sleep(500); // Pause for 500 milliseconds
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

public class PriorityWithSleep {
    public static void main(String[] args) {
        ThreadOne t1 = new ThreadOne(); // Create first thread
        t1.setPriority(8); // Set high priority

        ThreadTwo t2 = new ThreadTwo(); // Create second thread
        t2.setPriority(3); // Set low priority

        t1.start(); // Start first thread
        t2.start(); // Start second thread
    }
}

/*
O/P-
High Priority Thread
Low Priority Thread
High Priority Thread
Low Priority Thread
High Priority Thread
Low Priority Thread
High Priority Thread
Low Priority Thread
High Priority Thread
Low Priority Thread

Explanation:
1. setPriority(8) – Sets the first thread's priority to 8.
2. setPriority(3) – Sets the second thread's priority to 3.
3. sleep(500) – Pauses the current thread for 500 milliseconds.
4. start() – Starts both threads.

Higher priority does not guarantee that the High Priority Thread will execute first. Both threads can run in any order.
*/