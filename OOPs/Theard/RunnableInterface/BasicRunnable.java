// Q — Basic Runnable
// Create a class MyThread that implements Runnable.
// Override the run() method.
// Print "Thread is running".
// Create a Thread object and start it.

class MyThread implements Runnable { // Implement Runnable interface
    public void run() { // Define the task of the thread
        System.out.println("Thread is running");
    }
}

public class BasicRunnable {
    public static void main(String[] args) {
        MyThread obj = new MyThread(); // Create Runnable object

        Thread t1 = new Thread(obj); // Pass Runnable object to Thread
        t1.start(); // Start the new thread
    }
}

/*
O/P-
Thread is running

Explanation:
1. implements Runnable – Created a class using Runnable interface.
2. run() – Defined the task.
3. new MyThread() – Created a Runnable object.
4. new Thread(obj) – Passed the Runnable object to Thread.
5. t1.start() – Started the thread.

Runnable defines the task, and Thread executes it.
*/