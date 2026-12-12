// Q — Runnable with Numbers
// Create a class MyThread that implements Runnable.
// Print numbers from 1 to 5 inside run().
// Start the thread using a Thread object.

class MyThread implements Runnable { // implement runnable interface 
    public void run() { // task of the thread
        for (int i = 1; i < 6; i++) { // loop from 1 to 5
            System.out.println(i); // print numbers
        }
    }
}

public class RunnableWithNumbers { // main class
    public static void main(String[] args) { // main method
        MyThread obj = new MyThread(); // create object of MyThrad class which implements Runnable

        Thread t1 = new Thread(obj); // pass runnable object to thread
        t1.start(); // start the thread
    }
}

/*
O/P-
1
2
3
4
5
*/