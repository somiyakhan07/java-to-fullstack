// Q6 — Synchronized vs Non-Synchronized
//
// Create two Counter classes.
//
// First class should use a normal increment() method.
//
// Second class should use a synchronized increment() method.
//
// Create two threads for each Counter object.
//
// Both threads should increment count 1,000 times.
//
// Print and compare both final counts.
//
// Observe the difference between synchronized
// and non-synchronized methods.

// Q6 — Synchronized vs Non-Synchronized

class CounterOne {
    int count = 0; // Shared variable

    public void increment() { // Normal method without synchronization
        count++; // Increase count by 1
    }
}

class CounterTwo {
    int count = 0; // Shared variable

    public synchronized void increment() { // Only one thread at a time using the same lock
        count++; // Increase count by 1
    }
}

public class SynchronizedVsNonSynchronized {
    public static void main(String[] args) throws InterruptedException {

        CounterOne c1 = new CounterOne(); // Create normal counter

        Runnable obj1 = () -> { // Task for normal counter
            for (int i = 1; i <= 1000; i++) {
                c1.increment(); // Increment normal counter
            }
        };

        CounterTwo c2 = new CounterTwo(); // Create synchronized counter

        Runnable obj2 = () -> { // Task for synchronized counter
            for (int i = 1; i <= 1000; i++) {
                c2.increment(); // Increment synchronized counter
            }
        };

        Thread t1 = new Thread(obj1); // First normal thread
        Thread t2 = new Thread(obj1); // Second normal thread

        Thread t3 = new Thread(obj2); // First synchronized thread
        Thread t4 = new Thread(obj2); // Second synchronized thread

        t1.start(); // Start first normal thread
        t2.start(); // Start second normal thread
        t3.start(); // Start first synchronized thread
        t4.start(); // Start second synchronized thread

        t1.join(); // Wait for first normal thread
        t2.join(); // Wait for second normal thread
        t3.join(); // Wait for first synchronized thread
        t4.join(); // Wait for second synchronized thread

        System.out.println("Normal Counter: " + c1.count);
        System.out.println("Synchronized Counter: " + c2.count);
    }
}

/*
Normal Counter: 1639
Synchronized Counter: 2000
 */