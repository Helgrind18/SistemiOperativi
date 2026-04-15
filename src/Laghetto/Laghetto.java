package Laghetto;

import java.util.Random;

public abstract class Laghetto {
    protected abstract void inizia(int t) throws InterruptedException;
    protected abstract void finisci(int t) throws InterruptedException;
    protected final int minPesci = 50;
    protected final int maxPesci = 200;
    protected final int pescatori =40;
    private Random random = new Random();
    protected int pesciAttuali = random.nextInt(maxPesci-minPesci+1)+minPesci;
    protected final int addetti = 5;
    protected void test() throws InterruptedException{
        for (int i = 0; i < addetti; i++) {
            Addetto a = new Addetto(this,1);
            a.start();
        }
        for (int i = 0; i < pescatori; i++) {
            Pescatore p = new Pescatore(this,0);
            p.start();
        }
    }
}
