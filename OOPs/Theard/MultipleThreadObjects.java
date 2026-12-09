// Q4 — Multiple Objects of Same Thread Class
// Create one class MyThread that extends Thread.
// Print numbers from 1 to 5 inside run().
// Create two objects of MyThread.
// Start both threads.

class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}

public class MultipleThreadObjects {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();

        MyThread t2 = new MyThread();
        t2.start();
    }

}

/*
O/P-
1
1
2
3
4
2
5
3
4
5

Explanation:
1. MyThread – Created one thread class.
2. run() – Prints numbers from 1 to 5.
3. t1 and t2 – Created two objects of the same thread class.
4. start() – Started both objects as separate threads.
5. Both threads print numbers independently, so their outputs can mix.
6. Output order may change every time because both threads execute simultaneously
*/