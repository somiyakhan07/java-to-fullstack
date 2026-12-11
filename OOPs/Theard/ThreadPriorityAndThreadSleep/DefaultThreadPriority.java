// Q2 — Default Thread Priority
// Create a class MyThread that extends Thread.
// Print the thread priority inside run().
// Create its object and start it.
// Observe the default priority.

class MyThread extends Thread { // create a Thread class
    public void run() { // task of the Thread
        System.out.println(getPriority()); // Prints thread's priority
    }
}

public class DefaultThreadPriority {
    public static void main(String[] args) {
        MyThread t = new MyThread(); // create Thread object
        t.start(); // start the Thread
    }

}

// O/P-
// 5

// getPriority() – Returns the thread's priority.
// 5 – Default priority (NORM_PRIORITY) for a newly created thread here