// Q — BLOCKED State
// Create two threads.
// Use a synchronized method.
// Make the first thread hold the lock for some time.
// Make the second thread try to access the same method.
// Check the second thread's state while waiting

// Q6 — BLOCKED State

class Shared {
    public synchronized void display() {
        System.out.println(Thread.currentThread().getName() + " is running");

        try {
            Thread.sleep(2000); // hold the lock for 2 seconds
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}

public class BLOCKEDState {
    public static void main(String[] args) throws InterruptedException {

        Shared obj = new Shared();

        Thread t1 = new Thread(() -> obj.display(), "Thread 1");
        Thread t2 = new Thread(() -> obj.display(), "Thread 2");

        t1.start(); // gets the lock first

        Thread.sleep(100);

        t2.start(); // waits for t1's lock

        Thread.sleep(100);

        System.out.println(t2.getState()); // BLOCKED

        t1.join();
        t2.join();
    }
}

/*
O/P-
Thread 1 is running
BLOCKED
Thread 2 is running
*/
