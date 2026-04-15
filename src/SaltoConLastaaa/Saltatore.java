package SaltoConLastaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Saltatore extends Thread {
    private Salto s;
    private final int numMaglia;
    public Saltatore(Salto salto, int i) {
        s = salto;
        numMaglia = i;
    }

    private Random random = new Random();
    protected float altezza;

    public float getAltezza() {
        return altezza;
    }

    public void setAltezza(float altezza) {
        this.altezza = altezza;
    }

    public int getNumMaglia() {
        return numMaglia;
    }

    @Override
    public void run() {
        try {
            s.inizio(this);
            System.out.println("Posizione di "+numMaglia+" "+s.arrivo(this));
        }catch (InterruptedException e){}
    }
}
