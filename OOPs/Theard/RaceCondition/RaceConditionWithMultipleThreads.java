// Q3 — Race Condition with Multiple Threads
//
// Create a shared Counter class.
//
// Create five threads.
//
// Each thread should increment count 1,000 times.
//
// Print the final count.
//
// Expected Result: 5000

class Counter {
    int count = 0; // Shared variable

    public void increment() {
        count++; // Increase count by 1
    }
}

public class RaceConditionWithMultipleThreads {
    public static void main(String[] args) throws InterruptedException {

        Counter c = new Counter(); // Create one shared Counter object

        // Create five Runnable tasks
        Runnable obj1 = () -> {
            for (int i = 1; i <= 1000; i++) {
                c.increment();
            }
        };

        Runnable obj2 = () -> {
            for (int i = 1; i <= 1000; i++) {
                c.increment();
            }
        };

        Runnable obj3 = () -> {
            for (int i = 1; i <= 1000; i++) {
                c.increment();
            }
        };

        Runnable obj4 = () -> {
            for (int i = 1; i <= 1000; i++) {
                c.increment();
            }
        };

        Runnable obj5 = () -> {
            for (int i = 1; i <= 1000; i++) {
                c.increment();
            }
        };

        Thread t1 = new Thread(obj1); // Create first thread
        Thread t2 = new Thread(obj2); // Create second thread
        Thread t3 = new Thread(obj3); // Create third thread
        Thread t4 = new Thread(obj4); // Create fourth thread
        Thread t5 = new Thread(obj5); // Create fifth thread

        t1.start(); // Start first thread
        t2.start(); // Start second thread
        t3.start(); // Start third thread
        t4.start(); // Start fourth thread
        t5.start(); // Start fifth thread

        t1.join(); // Wait for first thread
        t2.join(); // Wait for second thread
        t3.join(); // Wait for third thread
        t4.join(); // Wait for fourth thread
        t5.join(); // Wait for fifth thread

        System.out.println(c.count); // Print final count
    }
}

// 4506

/*
Explanation:
- Five threads × 1,000 increments = expected 5,000.
- All five threads share the same Counter object.
- No synchronized is used, so race condition is possible.
- Your output 4506 is an example of a race condition. The exact result can vary each run. 
*/