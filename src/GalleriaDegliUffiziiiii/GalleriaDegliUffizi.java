package GalleriaDegliUffiziiiii;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public abstract class GalleriaDegliUffizi {
    protected abstract void iniziaVisita(int lingua) throws InterruptedException;

    protected abstract void esci(int lingua) throws InterruptedException;

    protected abstract void attendiVisitatori(int lingua) throws InterruptedException;

    protected abstract void terminaVisita(int lingua) throws InterruptedException;

    private Random random = new Random();
    protected final int numGuide = 5;
    protected void test(int numGuide, int numVisitatori) throws InterruptedException{
        for (int i = 0; i < numGuide; i++) {
            Guida g = new Guida(this,i);
            g.setDaemon(true);
            g.start();
        }
        for (int i = 0; i < numVisitatori; i++) {
            Visitatore v = new Visitatore(this,random.nextInt(numGuide));
            v.start();

        }
    }
}
