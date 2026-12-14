// Q — TIMED_WAITING State
// Create a thread.
// Use Thread.sleep(2000) inside run().
// Start the thread.
// Check its state while it is sleeping.

class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) { // print numbers from 1 to 10
            System.out.println(i);

            try {
                Thread.sleep(2000); // thread enters TIMED_WAITING
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

public class TIMED_WAITINGState {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();

        t1.start(); // start the thread

        Thread.sleep(100); // give t1 time to enter sleep()

        System.out.println(t1.getState()); // check thread state
    }
}

/*
O/P-
1
TIMED_WAITING
2
3
4
5
6
7
8
9
10
*/