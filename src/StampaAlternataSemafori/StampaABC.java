package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;

public class StampaABC {
    static int Npermessi = 1;
    static Semaphore mutexA = new Semaphore(Npermessi);
    static Semaphore mutexB = new Semaphore(0);
    static Semaphore mutexC = new Semaphore(0);
    static class ThreadA extends Thread{
        @Override
        public void run() {
            try {
                mutexA.acquire(Npermessi);
                System.out.print("A");
                mutexB.release(Npermessi);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    static class ThreadB extends Thread{
        @Override
        public void run() {
            try {
                mutexB.acquire(Npermessi);
                System.out.print("B");
                mutexC.release(Npermessi);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    static class ThreadC extends Thread{
        @Override
        public void run() {
            try {
                mutexC.acquire(Npermessi);
                System.out.print("C ");
                mutexA.release(Npermessi);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        while (true) {
            ThreadA a = new ThreadA();
            ThreadB b = new ThreadB();
            ThreadC c = new ThreadC();
            a.start();
            b.start();
            c.start();
            Thread.sleep(1000);
        }
    }
}
