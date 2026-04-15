package Snowboarder;

import java.util.TreeMap;

public abstract class Gara {
    protected abstract void partenza(Snowboarder s) throws InterruptedException;
    protected abstract int arrivo(Snowboarder s) throws InterruptedException;
    protected abstract boolean stampaEprossimo() throws InterruptedException;
    protected abstract void classificaFinale() throws InterruptedException;
    protected final int N = 10;
    protected TreeMap<Snowboarder,Integer> classifica = new TreeMap<>(new Comparatore());
    protected void test() throws InterruptedException{
        Addetto a = new Addetto(this);
        a.setDaemon(true);
        a.start();
        for (int i = 0; i < N; i++) {
            Snowboarder s = new Snowboarder(this,i);
            s.start();
        }
        a.join();
    }
}
