package SaltoConLastaa;

import java.util.Map;
import java.util.TreeMap;

public abstract class Salto {
    protected abstract void inizio(Saltatore s) throws InterruptedException;
    protected abstract int arrivo(Saltatore s) throws InterruptedException;
    protected abstract boolean successivo() throws InterruptedException;
    protected final int NSALTATORI = 50;
    protected int numSaltatoreCorrente = 0;
    protected Map<Saltatore,Float> classifica = new TreeMap<>(new MioComparatore());
    protected void test(int numSaltatori) throws InterruptedException{
        Giudice g = new Giudice(this);
        g.setDaemon(true);
        g.start();
        for (int i = 0; i < numSaltatori; i++) {
            Saltatore s = new Saltatore(this,i);
            s.start();
        }
        g.join();
    }
}
