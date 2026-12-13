// Q5 — Prevent Race Condition Using Synchronized Block
//
// Create a Counter class with count = 0.
//
// Create an increment() method.
//
// Use a synchronized block inside the increment() method.
//
// Create two threads.
//
// Both threads should increment count 1,000 times.
//
// Print the final count.
//
// Expected Result: 2000

// Q5 — Prevent Race Condition Using Synchronized Block

class Counter {
    int count = 0; // Shared variable accessed by both threads

    public void increment() { // Normal method
        // synchronized Block
        synchronized(this) { // Allow one thread at a time using this object's lock
            count++; // Increase shared count by 1
        }
    }
}

public class SynchronizedBlock {
    public static void main(String[] args) throws InterruptedException {

        Counter c = new Counter(); // Create one shared Counter object

        Runnable obj1 = () -> { // First Runnable task
            for (int i = 1; i <= 1000; i++) {
                c.increment(); // First thread increments count
            }
        };

        Runnable obj2 = () -> { // Second Runnable task
            for (int i = 1; i <= 1000; i++) {
                c.increment(); // Second thread increments count
            }
        };

        Thread t1 = new Thread(obj1); // Create first thread
        Thread t2 = new Thread(obj2); // Create second thread

        t1.start(); // Start first thread
        t2.start(); // Start second thread

        t1.join(); // Wait for first thread to finish
        t2.join(); // Wait for second thread to finish

        System.out.println(c.count); // Print final count
    }
}

/*
O/P-
2000

*/