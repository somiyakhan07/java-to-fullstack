// Q — Multiple Runnable Threads
// Create two classes ThreadOne and ThreadTwo.
// Both should implement Runnable.
// First prints numbers from 1 to 5.
// Second prints letters from A to E.
// Create two Thread objects and start both.

class ThreadOne implements Runnable { // First task using Runnable
    public void run() { // Task executed by the thread
        for (int i = 1; i < 6; i++) {
            System.out.println(i); // Print numbers from 1 to 5
        }
    }
}

class ThreadTwo implements Runnable { // Second task using Runnable
    public void run() { // Task executed by the thread
        for (char i = 'A'; i < 'F'; i++) {
            System.out.println(i); // Print characters from A to E
        }
    }
}

public class MultipleRunnableThreads {
    public static void main(String[] args) {
        ThreadOne obj1 = new ThreadOne(); // Create first Runnable object
        Thread t1 = new Thread(obj1); // Pass Runnable object to Thread
        t1.start(); // Start first thread

        ThreadTwo obj2 = new ThreadTwo(); // Create second Runnable object
        Thread t2 = new Thread(obj2); // Pass Runnable object to Thread
        t2.start(); // Start second thread
    }
}

/*
O/P-
1
2
3
4
5
A
B
C
D
E
*/
