package SaltoConLAsta;


import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public abstract class Salto {
    protected final int NSaltatori = 50;
    protected int saltatoriRimanenti = 1;
    protected ArrayList<Saltatore> classifica = new ArrayList<>(NSaltatori);
    protected Saltatore [] saltatori = new Saltatore[NSaltatori];

    public abstract void inizio(Saltatore s) throws InterruptedException;
    public abstract int arrivo(Saltatore s) throws InterruptedException;
    public abstract boolean successivo() throws InterruptedException;

    public void test(int NumSaltatori) throws InterruptedException {
        Giudice g = new Giudice(this);
        g.setDaemon(true);
        g.start();
        for (int i = 0; i < saltatori.length; i++) {
            saltatori[i] = new Saltatore(this,i);
            saltatori[i].start();
        }
        for (int i = 0; i < saltatori.length; i++) {
            saltatori[i].join();
        }
        g.join();
    }
}
