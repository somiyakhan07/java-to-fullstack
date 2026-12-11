// Q1 — Set Thread Priority
// Create a class MyThread that extends Thread.
// Print a message inside run().
// Create an object and set its priority to 8.
// Print its priority using getPriority().
// Start the thread.

class MyThread extends Thread { // Create a Thread Class
    public void run() { // Task of the Thread
        System.out.println("in MyThread");
    }
}

public class SetThreadPriority {
    public static void main(String[] args) {
        MyThread tp = new MyThread(); // Create a Thread Class
        tp.setPriority(8); // set thread priority to 8
        System.out.println(tp.getPriority()); // get Thread priority 
        tp.start(); // start the Thread

    }

}
