// Q — NEW and RUNNABLE States
// Create a thread using the Thread class.
// Print its state before start().
// Start the thread.
// Print its state again.
// Observe the difference.

class MyThread extends Thread { // Thread class
    public void run() { // task executed by the thread
        System.out.println("Thread is running"); // print message
    }
}

public class NEWandRUNNABLEStates {
    public static void main(String[] args) {
        MyThread t1 = new MyThread(); // create thread object

        System.out.println(t1.getState()); // state before start(): NEW

        t1.start(); // start a new thread

        System.out.println(t1.getState()); // state after start(): usually RUNNABLE
    }
}

/*
O/P (possible output):

NEW
RUNNABLE
Thread is running

Explanation:
Since the thread may finish quickly, the second getState() could also return TERMINATED.
- NEW — Thread object created, but not started.
- RUNNABLE — Thread started and ready to run or running.
*/