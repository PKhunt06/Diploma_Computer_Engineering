// P-8-A Write a program that executes two threads. One thread displays “Thread1” every 1000 milliseconds, and 
//       the other displays “Thread2” every 2000 milliseconds. Create the threads by extending the Thread class

class Thread1 extends Thread {
    public void run() {
        while (true) {
            try {
                System.out.println("Thread1");
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class Thread2 extends Thread {
    public void run() {
        while (true) {
            try {
                System.out.println("Thread2");
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();

        t1.start();
        t2.start();
    }
}
