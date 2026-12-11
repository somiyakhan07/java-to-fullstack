// Q3 — Minimum, Maximum and Normal Priority
// Create three thread objects.
// Set their priorities to:
// MIN_PRIORITY, NORM_PRIORITY and MAX_PRIORITY.
// Print all three priorities.
// Start all three threads.

class MyThread extends Thread { // Create Thread class
    public void run() { // Task of the thread
        System.out.println(getPriority()); // Print thread priority
    }
}

public class ThreadPriorityLevels {
    public static void main(String[] args) {
        MyThread t1 = new MyThread(); // Create first thread
        t1.setPriority(Thread.MIN_PRIORITY); // Set priority to 1

        MyThread t2 = new MyThread(); // Create second thread
        t2.setPriority(Thread.NORM_PRIORITY); // Set priority to 5

        MyThread t3 = new MyThread(); // Create third thread
        t3.setPriority(Thread.MAX_PRIORITY); // Set priority to 10
        
        System.out.println("---Print Priority---");
        System.out.println(t1.getPriority()); // Print first priority
        System.out.println(t2.getPriority()); // Print second priority
        System.out.println(t3.getPriority()); // Print third priority

        System.out.println("---Thread Started---");
        t1.start(); // Start first thread
        t2.start(); // Start second thread
        t3.start(); // Start third thread
    }
}

/*
---Print Priority---
1
5
10
---Thread Started---
1
5
10

Explanation:
- MIN_PRIORITY = 1 (Lowest)
- NORM_PRIORITY = 5 (Normal)
- MAX_PRIORITY = 10 (Highest)
- getPriority() returns the priority.
- start() starts each thread.
*/