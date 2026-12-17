// P-8-B Write a program that executes two threads. One thread will print the even numbers and another thread will print odd numbers from 1 to 200.

public class EvenOddThreads {
    static class EvenThread extends Thread {
        @Override
        public void run() {
            for (int i = 2; i <= 200; i += 2) {
                System.out.print(" " + i + " ");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    static class OddThread extends Thread {
        @Override
        public void run() {
            for (int i = 1; i < 200; i += 2) {
                System.out.print(" " + i + " ");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        Thread evenThread = new EvenThread();
        Thread oddThread = new OddThread();

        oddThread.start();
        evenThread.start();

        try {
            evenThread.join();
            oddThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
