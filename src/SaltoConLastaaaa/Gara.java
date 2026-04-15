package SaltoConLastaaaa;

import java.util.*;

public abstract class Gara {
    protected abstract void inizio(Saltatore s) throws InterruptedException;

    protected abstract int arrivo(Saltatore s) throws InterruptedException;

    protected abstract boolean successivo() throws InterruptedException;

    protected Map<Saltatore,Float> classifica = new TreeMap<>(new Comparator<Saltatore>() {
        @Override
        public int compare(Saltatore o1, Saltatore o2) {
            return Float.compare(o2.getAltezza(),o1.getAltezza());
        }
    });
    protected final int N = 50;
    protected void test(int N) throws InterruptedException{
        Giudice g = new Giudice(this);
        g.setDaemon(true);
        g.start();
        for (int i = 0; i < N; i++) {
            Saltatore s = new Saltatore(this,i);
            s.start();
        }
        g.join();
    }
}
