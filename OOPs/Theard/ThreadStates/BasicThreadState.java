// Q — Basic Thread State
// Create a Thread object.
// Print its state before calling start().
// Start the thread.
// Print its state using getState().
// Print "Thread is running" inside run().

// Q1 — Basic Thread State

class MyThread extends Thread { // Create thread using Thread class

    public void run() { // Task executed by thread
        System.out.println("Thread is running"); // Print message
    }
}

public class BasicThreadState {
    public static void main(String[] args) {

        MyThread t1 = new MyThread(); // Create Thread object

        System.out.println(t1.getState()); // Check state before start(): NEW

        t1.start(); // Start new thread

        System.out.println(t1.getState()); // Check current thread state
    }
}

/*
Output before t1.start() starting thread
NEW

Output after t1.start() starting thread 
RUNNABLE
Thread id running
*/