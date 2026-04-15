package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;

public class StampaABA {
    static Semaphore mutexA = new Semaphore(1);
    static Semaphore mutexB = new Semaphore(1);

    static class ThreadA extends Thread{
        public ThreadA() {
        }

        @Override
        public void run() {
            try {
                mutexA.acquire();
                System.out.print("A");
                mutexB.release();

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    static class ThreadB extends Thread{
        @Override
        public void run() {
            try {
                mutexB.acquire(2);
                System.out.print("B");
                mutexA.release(2);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        while (true) {
            ThreadA a = new ThreadA();
            ThreadB b = new ThreadB();
            a.start();
            b.start();
            Thread.sleep(1000);
        }
    }
}
