// Q2 — Race Condition Using Runnable
//
// Create a shared Counter class.
//
// Create two classes that implement Runnable.
//
// Both threads should access the same Counter object.
//
// Increment count 1,000 times each.
//
// Print the final count.
//
// Expected Result: 2000

class Counter {
    int count; // shared variable accessed by both the thread

    public void increment() { // normal method without synchronization
        count++; // increased shared count by 1
    }
}

public class RaceConditionUsingRunnable { // main class
    public static void main(String[] args) throws InterruptedException { // main method
        Counter c = new Counter(); // create one shared coounter object

        Runnable obj1 = () -> { // first runnable task
            for (int i = 1; i <= 1000; i++) {
                c.increment(); // first shared increment shared count
            }
        };

        Runnable obj2 = () -> { // secound runnable task
            for (int i = 1; i <= 1000; i++) {
                c.increment(); // second shared increment shared count
            }
        };

        Thread t1 = new Thread(obj1); // create first thread
        Thread t2 = new Thread(obj2); // create second thread

        t1.start(); // start first thread
        t2.start(); // start second thread

        t1.join(); // main thread waits for first thread to finish
        t2.join(); // main thread waits for second thread to finish

        System.out.println(c.count); // print final count after both thread finish
    }

}

/*
 * O/P-
 * 2000
 */