package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;

public class StampaAABB {
    static int permessiA = 2;
    static Semaphore mutexA = new Semaphore(permessiA);
    static Semaphore mutexB = new Semaphore(0);
    static class ThreadA extends Thread{
        public ThreadA() {
        }

        @Override
        public void run() {
            try {
                mutexA.acquire();
                System.out.print("A");
                permessiA--;
                if (permessiA == 0){
                    mutexB.release(2);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    static class ThreadB extends Thread{
        @Override
        public void run() {
            try {
                mutexB.acquire();
                System.out.print("B");
                permessiA++;
                if(permessiA == 2){
                    System.out.println();
                    mutexA.release(2);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        while (true) {
            ThreadA a = new StampaAABB.ThreadA();
            ThreadB b = new StampaAABB.ThreadB();
            a.start();
            b.start();

        }
    }
}
