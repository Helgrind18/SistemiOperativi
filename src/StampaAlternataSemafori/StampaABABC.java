package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;

public class StampaABABC {
    static Semaphore semA = new Semaphore(1);
    static Semaphore semB = new Semaphore(0);
    static AtomicBoolean AorC = new AtomicBoolean(false); //false ==> stampa A; true = stampa C

    static Semaphore semC = new Semaphore(0);
    static class ThreadA extends Thread{
        @Override
        public void run() {
            try {
                semA.acquire();
                System.out.print("A");
                semB.release();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    static class ThreadB extends Thread{
        @Override
        public void run() {
            try {
                semB.acquire();
                System.out.print("B");

                if(!AorC.get()){
                    semA.release();
                }
                else {
                    semC.release();
                }
                AorC.set(!AorC.get()); // questo perchè: se AorC è true stampa C, però se rimanesse true, stamperebbe sempre C senza mai stampare A
                                       // vale lo stesso per A. così facendo andiamo ad alternare

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }


        }
    }
    static class ThreadC extends Thread{
        @Override
        public void run() {
            //C è vincolato a stampare solamente A
            try {
                semC.acquire();
                System.out.println("C ");
                semA.release();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < 500000; i++) {
            ThreadA a = new ThreadA();
            ThreadB b = new ThreadB();
            ThreadC c = new ThreadC();
            a.start();
            b.start();
            c.start();
        }
            //Thread.sleep(1000);

    }
}
