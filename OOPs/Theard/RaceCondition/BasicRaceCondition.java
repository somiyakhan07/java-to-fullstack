// Q1 — Basic Race Condition
//
// Create a Counter class with count = 0.
//
// Create an increment() method that increases count by 1.
//
// Create two threads.
// Both threads should increment count 1,000 times.
//
// Print the final count.
//
// Expected Result: 2000

class Counter {
    int count = 0; // Shared variable accessed by both threads

    public void increment() { // Normal method without synchronization
        count++; // Increase shared count by 1 (not an atomic operation)
    }
}

public class BasicRaceCondition {
    public static void main(String[] args) throws InterruptedException {

        Counter c = new Counter(); // Create one shared Counter object

        // First Runnable task
        Runnable obj1 = () -> {
            for (int i = 1; i <= 1000; i++) {
                c.increment(); // First thread increments shared count
            }
        };

        // Second Runnable task
        Runnable obj2 = () -> {
            for (int i = 1; i <= 1000; i++) {
                c.increment(); // Second thread increments the same count
            }
        };

        Thread t1 = new Thread(obj1); // Create first thread
        Thread t2 = new Thread(obj2); // Create second thread

        t1.start(); // Start first thread
        t2.start(); // Start second thread

        t1.join(); // Main thread waits for first thread to finish
        t2.join(); // Main thread waits for second thread to finish

        System.out.println(c.count); // Print final count after both threads finish
    }
}


/*
O/P-
2000
*/