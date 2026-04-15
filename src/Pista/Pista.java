package Pista;

import java.util.LinkedList;

public abstract class Pista {
    public abstract void noleggia() throws InterruptedException;
    public abstract int entraInPista() throws InterruptedException;
    public abstract void lasciaPista() throws InterruptedException;
    public abstract void riconsegna() throws InterruptedException;

    private LinkedList<Pilota> piloti = new LinkedList<>();
    protected int smallKart = 4;
    protected int largeKart = 8;
    protected final int maxKart = 6;
    protected int kartAttuali = 0;
    protected int [] kartisti = new int[2];


    public void test(int numPilotiMinorenni, int numPilotiMaggiorenni) throws InterruptedException {
        kartisti[0] = numPilotiMinorenni;
        kartisti[1] = numPilotiMaggiorenni;
        for (int i = 0; i < numPilotiMinorenni; i++) {
            Pilota p = new Pilota(this,0);
            piloti.addLast(p);
            p.start();
        }
        for (int i = 0; i < numPilotiMaggiorenni; i++) {
            Pilota p = new Pilota(this,1);
            piloti.addLast(p);
            p.start();
        }
        for(Pilota p: piloti){
            p.join();
        }
    }
}
