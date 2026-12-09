// Q5 — Main Thread
// Print a message from the main() method.
// Create another thread and print a message inside run().
// Start the new thread.
// Observe that both Main Thread and the new thread execute

class MyThread extends Thread {
    public void run(){
        System.out.println("in MyThread");
    }
}

public class MainThread {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();

        System.out.println("in main");
    }
    
}

/*
O/P-
in main
in MyThread

Explanation:
1. main() – Runs inside the Main Thread.
2. MyThread – Created a new thread class.
3. run() – Contains the task of the new thread.
4. t1.start() – Starts the new thread.
5. println("in main") – Prints a message from the Main Thread.
6. Java automatically starts the Main Thread. We created one more thread, so both execute independently.
*/
