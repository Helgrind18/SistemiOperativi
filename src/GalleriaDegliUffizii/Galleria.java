package GalleriaDegliUffizii;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public abstract class Galleria {
    protected abstract void iniziaVisita(int lingua) throws InterruptedException;
    protected abstract void esci(int lingua) throws InterruptedException;
    protected abstract void attendiVisitatori(int lingua) throws InterruptedException;
    protected abstract void terminaVisita(int lingua) throws InterruptedException;
    private Random random = new Random();
    private final int minCreazione =1;
    private final int maxCreazione = 2;
    protected final int guide = 5;
    protected final int maxVisitatori = 30;

    protected void test(int numGuide, int numVisitatori) throws InterruptedException{
        for (int i = 0; i < numGuide; i++) {
            Guida g = new Guida(this,i);
            g.setDaemon(true);
            g.start();
        }
        for (int i = 0; i < numVisitatori; i++) {
            Visitatore v = new Visitatore(this);
            v.start();
            //TimeUnit.SECONDS.sleep(random.nextInt((maxCreazione-minCreazione+1)+minCreazione));
        }
    }
}
