package Snowboarder;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Snowboarder extends Thread{
    private Gara g;
    private int numeroSnowboarder;
    private int tempo;
    public Snowboarder(Gara gara, int i) {
        g = gara;
        numeroSnowboarder = i;
    }

    public int getTempo() {
        return tempo;
    }

    public int getNumeroSnowboarder() {
        return numeroSnowboarder;
    }

    public void setTempo(int tempo) {
        this.tempo = tempo;
    }

    @Override
    public void run() {
        try {
            g.partenza(this);
            TimeUnit.SECONDS.sleep(2);
            tempo =  g.arrivo(this);

        }catch (InterruptedException e){}
    }
}
