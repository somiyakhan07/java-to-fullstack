// Q1 — Create a Basic Thread
// Create a class MyThread that extends Thread.
// Override the run() method.
// Print "Thread is running" inside run().
// Create its object in main() and call start().

class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
}

public class BasicThread {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start();
    }

}

/*
Explanation:

1. extends Thread – We created our own thread class using Java's Thread class.
2. run() – Wrote the task.
3. new MyThread() – Created an object of our thread class
4. t.start() – We started new thread that automatically executed run()
5. println() – Printed the message.

o/p -
Thread is running
*/