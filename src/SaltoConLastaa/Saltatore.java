package SaltoConLastaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Saltatore extends Thread{
    private Salto s;
    private int numMaglia ;
    private float altezza;

    private final int minAttesa = 1;
    private final int maxAttesa = 2;
    private Random random = new Random();
    public Saltatore(Salto salto, int i) {
        s = salto;
        numMaglia = i;

    }

    public int getNumMaglia() {
        return numMaglia;
    }

    public float getAltezza() {
        return altezza;
    }

    public void setAltezza(float altezza) {
        this.altezza = altezza;
    }

    @Override
    public void run() {
        try {
            s.inizio(this);
            TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+1)+minAttesa);
            int posTemporanea = s.arrivo(this);
            System.out.println("Posizione temporanea per il saltatore "+this.numMaglia+": "+posTemporanea);
        }catch (InterruptedException e){}
    }
}
