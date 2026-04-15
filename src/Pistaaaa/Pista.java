package Pistaaaa;

import java.util.Random;

public abstract class Pista {
    protected abstract void noleggia() throws InterruptedException;

    protected abstract int entraInPista() throws InterruptedException;

    protected abstract void lasciaPista() throws InterruptedException;

    protected abstract void riconsegna();
    protected final int S = 4;
    protected final int L = 8;
    protected int Sattuali = S;
    protected int Lattuali = L;
    protected final int M = 6;
    protected int kartAttuali = 0;
    private Random random = new Random();
    protected void test(int numPilotiMinorenni, int numPilotiMaggiorenni){
        for (int i = 0; i < numPilotiMaggiorenni; i++) {
            Pilota p = new Pilota(this,random.nextInt(99-18+1)+18);
            p.start();
        }
        for (int i = 0; i < numPilotiMinorenni; i++) {
            Pilota p = new Pilota(this,random.nextInt(18));
            p.start();
        }
    }
}
