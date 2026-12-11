// Q5 — Sleep in Multiple Threads
// Create two thread classes.
// First thread prints numbers from 1 to 5.
// Second thread prints letters from A to E.
// Add Thread.sleep(500) inside both loops.
// Start both threads.
// Observe their execution.

class ThreadOne extends Thread { // create thread class
    public void run() { // task of the thread
        for (int i = 1; i < 6; i++) { // loop from 1 to 5
            System.out.println(i); // print number 
            try { // handles InterrupedException
                Thread.sleep(500); // pause Thread for 500 milli second
            } catch (InterruptedException e) { 
                System.out.println(e.getMessage()); // print exception message
            }
        }
    }
}

class ThreadTwo extends Thread { // create thread class
    public void run() { // task of the thread
        for (char i = 'A'; i < 'F'; i++) { // loop from A to E
            System.out.println(i); // print character
            try { // handles InterruptedException
                Thread.sleep(500); // pause Thread for 500 milli second
            } catch (InterruptedException e) {
                System.out.println(e.getMessage()); // print exception message
            }
        }
    }
}

public class SleepInMultipleThreads {
    public static void main(String[] args) {
        ThreadOne t1 = new ThreadOne(); // create thread object
        t1.start(); // start the thread

        ThreadTwo t2 = new ThreadTwo(); // create thred object
        t2.start(); // start the thread

    }

}

/*
O/P-
1
A
2
B
3
C
4
D
E
5
*/
