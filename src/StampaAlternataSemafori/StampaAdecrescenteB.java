package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;

public class StampaAdecrescenteB {
    static int nRipetizioni = 4;
    static Semaphore semA = new Semaphore(nRipetizioni);
    static int cntA = 0;
    static Semaphore semB = new Semaphore(0);

    static class ThreadA extends Thread {
        @Override
        public void run() {
            try {
                if(nRipetizioni == 0){
                    return;
                }
                semA.acquire();
                System.out.print("A");
                cntA++;
                if (cntA == nRipetizioni) {
                    semB.release();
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
                semB.acquire();
                System.out.println("B");
                if(nRipetizioni == 0){
                    semA.release(1);
                    return;
                }
                cntA = 0;
                nRipetizioni--; // perchè al prossimo run dovrà fare una ripetizione in meno
                semA.release(nRipetizioni);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        while (nRipetizioni > 0) {
            ThreadA a = new ThreadA();
            ThreadB b = new ThreadB();
            a.start();
            b.start();
        }

    }
}
