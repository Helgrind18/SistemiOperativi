package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;

public class StampaACrescenteB {
    static int permessiA = 1;
    static int cntA = permessiA;
    static Semaphore mutexA = new Semaphore(permessiA);
    static Semaphore mutexB = new Semaphore(0);

    static class ThreadA extends Thread {
        public ThreadA() {
        }

        @Override
        public void run() {
            try {
                mutexA.acquire();
                System.out.print("A");
                permessiA--;
                if (permessiA == 0) {
                    mutexB.release(2);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    static class ThreadB extends Thread {
        @Override
        public void run() {
            try {
                mutexB.acquire();
                System.out.print("B");
                permessiA++;
                if(permessiA==2){
                    System.out.println();
                    cntA++;
                    permessiA = cntA;
                    mutexA.release(cntA);
                }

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

        }
    }
}
