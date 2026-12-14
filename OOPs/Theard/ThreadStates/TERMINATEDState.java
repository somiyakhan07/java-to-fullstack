// Q — TERMINATED State
// Create a thread that prints numbers from 1 to 5.
// Start the thread.
// Use join() to wait for completion.
// Print its state after completion.

class Num extends Thread { // Thread class
    public void run() { // task of the thread
        for (int i = 1; i < 6; i++) { // loop from 1 to 5
            System.out.println(i); // print numbers
        }
    }
}

public class TERMINATEDState { // main class
    public static void main(String[] args) throws InterruptedException { // main method and handles Interrupted Exception
        Num n = new Num(); // create thread object of class Num
        System.out.println(n.getState()); // state before start
        n.start(); // start the thread
        System.out.println(n.getState()); // state after starting (may vary)
        n.join(); // main thread waits until n finishes
        System.out.println(n.getState()); // Terminated state
    }

}

/*
 * O/P-
 * NEW
 * RUNNABLE
 * 1
 * 2
 * 3
 * 4
 * 5
 * TERMINATED
 * 
 * Explanation:
 * - join() makes the main thread wait until the specified thread completes
 * - After join() returns, the thread's state will be TERMINATED.
 * - The second getState() may show RUNNABLE or TERMINATED, depending on execution timing.
 */