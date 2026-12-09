// Q6 — Thread Execution Order
// Create two threads.
// First thread prints numbers from 1 to 5.
// Second thread prints letters from A to E.
// Start both threads.
// Observe their execution order.

class ThreadOne extends Thread { // First thread class
    public void run() { // Task of first thread
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}

class ThreadTwo extends Thread { // Second thread class
    public void run() { // Task of second thread
        for (char i = 'A'; i <= 'E'; i++) {
            System.out.println(i);
        }
    }
}

public class ThreadExecutionOrder { // main class
    public static void main(String[] args) { // main method
        ThreadOne t1 = new ThreadOne(); // Create first thread object
        t1.start(); // Start first thread

        ThreadTwo t2 = new ThreadTwo(); // Create second thread object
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