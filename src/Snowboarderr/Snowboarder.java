package Snowboarderr;

import java.util.Random;

public class Snowboarder extends Thread{
    private Gara g;
    private int numero ;
    private Float tempo;
    public Snowboarder(Gara gara, int i) {
        g = gara;
        numero = i;
    }

    public int getNumero() {
        return numero;
    }

    private Random random = new Random();
    private final int minDiscesa = 1;
    private final int maxDiscesa = 5;

    public void setTempo(Float tempo) {
        this.tempo = tempo;
    }

    public Float getTempo() {
        return tempo;
    }

    @Override
    public void run() {
        try {
            g.partenza(this);
            random.nextInt((maxDiscesa-minDiscesa+1)+minDiscesa);
            System.out.println("Posizione temporanea per "+getNumero()+": "+g.arrivo(this));
        }catch (InterruptedException e){}
    }
}
