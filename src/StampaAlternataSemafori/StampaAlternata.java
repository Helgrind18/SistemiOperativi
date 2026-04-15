package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;

public class StampaAlternata {
    static Semaphore mutex = new Semaphore(0);
    public static void main(String[] args) throws InterruptedException {
        int nSecondi = 5;
        for (int i = 0; i < nSecondi; i++) {
            ThreadStampa a = new ThreadA("A");
            ThreadStampa b = new ThreadB("B");
            a.start();
            b.start();
            Thread.sleep(1000);
        }
        System.out.println("end");
    }
}
