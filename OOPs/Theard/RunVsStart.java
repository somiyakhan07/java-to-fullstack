// Q2 — Run vs Start
// Create a class MyThread that extends Thread.
// Override the run() method and print a message.
// In main(), call run() directly.
// Then create another object and call start().
// Observe the difference.

class MyThread extends Thread {
    public void run() {
        System.out.println("In MyThread Class");
    }
}

class OtherThread extends Thread {
    public void run() {
        System.out.println("In OtherThread Class");
    }
}

public class RunVsStart {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.run();

        OtherThread t2 = new OtherThread();
        t2.start();
    }

}
/*
Explanation:
1. MyThread - We created our 1st thread class 
2. OtherThread - We created our 2nd thread class
3. new MyThread(); - Create new object of MyThread
4. new OtherThread(); - Create new object of OtherThread
5. t1.run() – Called run() directly like a normal method.
6. t2.start() – Started a new thread, which executes run().
7. Important: run() does not create a new thread, but start() does.
O/P- 
In MyThread Class
In OtherThread Class
*/
