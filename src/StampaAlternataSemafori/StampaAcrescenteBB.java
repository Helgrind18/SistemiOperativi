package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;

public class StampaAcrescenteBB { //ABB AABB AAABB AAAABB
    static int cntA = 1;
    static int permessiA = 1;
    static Semaphore mutexA = new Semaphore(permessiA);
    static int cntB = 0;
    static Semaphore mutexB = new Semaphore(0);
    static class ThreadA extends Thread {
        @Override
        public void run() {
            try {
                mutexA.acquire();
                System.out.print("A");
                permessiA--;
                if(permessiA == 0){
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
                cntB++;
                if(cntB == 2){
                    cntB = 0;
                    System.out.print(" ");
                    cntA++;
                    permessiA = cntA;
                    mutexA.release(permessiA);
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
            Thread.sleep(1000);
        }
    }

}
