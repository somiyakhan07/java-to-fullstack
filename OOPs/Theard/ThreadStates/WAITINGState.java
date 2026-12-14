// Q — WAITING State
// Create two threads.
// Make the first thread wait using join().
// Check its state while it is waiting.
// Observe its state after the second thread finishes.

class ThreadOne extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}

class ThreadTwo extends Thread {
    public void run() {
        for (int i = 6; i <= 10; i++) {
            System.out.println(i);
        }
    }
}

public class WAITINGState {
    public static void main(String[] args) throws InterruptedException {
        ThreadOne t1 = new ThreadOne();
        ThreadTwo t2 = new ThreadTwo();

        t1.start();
        t2.start();

        t1.join(); // main thread waits until t1 finishes

        System.out.println(t1.getState()); // TERMINATED
        System.out.println(t2.getState()); // may be RUNNABLE or TERMINATED
    }
}

/*
O/p-
1
2
3
4
5
6
TERMINATED
7
8
RUNNABLE
9
10
*/