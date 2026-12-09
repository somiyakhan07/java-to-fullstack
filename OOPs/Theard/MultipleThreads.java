// Q3 — Multiple Threads
// Create two classes ThreadOne and ThreadTwo.
// Both classes should extend Thread.
// Print different messages inside their run() methods.
// Create both objects and start both threads.

class ThreadOne extends Thread {
    public void run() {
        System.out.println("Thread Started in ThreadOne");
    }
}

class ThreadTwo extends Thread {
    public void run() {
        System.out.println("Thread Started in ThreadTwo");
    }
}

public class MultipleThreads {
    public static void main(String[] args) {
        ThreadOne t1 = new ThreadOne();
        t1.start();

        ThreadTwo t2 = new ThreadTwo();
        t2.start();
    }

}

/*
O/P-
Thread Started in ThreadOne
Thread Started in ThreadTwo

Explanation:
1. ThreadOne and ThreadTwo – Created two separate thread classes.
2. extends Thread – Made both classes threads.
3. run() – Defined what each thread will do.
4. new ThreadOne() and new ThreadTwo() – Created objects of both classes.
5. start() – Started both threads to execute their tasks independently.
6. We created two threads, gave each a different task, and started both using start(). 
Their execution order can change.
 */