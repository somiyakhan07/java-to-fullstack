// Q — Runnable with Thread Priority
// Create two Runnable classes.
// First prints "High Priority Thread" 5 times.
// Second prints "Low Priority Thread" 5 times.
// Create Thread objects for both.
// Set priorities to 8 and 3.
// Start both threads.

class ThreadOne implements Runnable { // First task using Runnable
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("High Priority Thread");
        }
    }
}

class ThreadTwo implements Runnable { // Second task using Runnable
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Low Priority Thread");
        }
    }
}

public class RunnableWithThreadPriority {
    public static void main(String[] args) {
        ThreadOne obj1 = new ThreadOne(); // Create first Runnable object
        Thread t1 = new Thread(obj1); // Create first Thread
        t1.setPriority(8); // Set high priority

        ThreadTwo obj2 = new ThreadTwo(); // Create second Runnable object
        Thread t2 = new Thread(obj2); // Create second Thread
        t2.setPriority(3); // Set low priority

        t1.start(); // Start first thread
        t2.start(); // Start second thread
    }
}

/*
O/P-
High Priority Thread
High Priority Thread
High Priority Thread
High Priority Thread
High Priority Thread
Low Priority Thread
Low Priority Thread
Low Priority Thread
Low Priority Thread
Low Priority Thread
*/