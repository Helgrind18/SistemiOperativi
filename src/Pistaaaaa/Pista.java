package Pistaaaaa;

import java.util.Random;

public abstract class Pista {
    protected abstract void noleggia() throws InterruptedException;
    protected abstract int entraInPista() throws InterruptedException;
    protected abstract void lasciaPista();
    protected abstract void riconsegna();

    protected final int M = 6;
    protected final int S = 20;
    protected final int L = 40;
    protected final int [] kartAttuali= {S,L};
    protected int kartInPista = 0;
    private Random random = new Random();
    protected void test(int numMinorenni, int numMaggiorenni){
        for (int i = 0; i < numMinorenni; i++) {
            Pilota p = new Pilota(this,random.nextInt(18));
            p.start();
        }
        for (int i = 0; i < numMaggiorenni; i++) {
           Pilota p = new Pilota(this,random.nextInt(99-18+1)+1);
           p.start();
        }
    }
}
