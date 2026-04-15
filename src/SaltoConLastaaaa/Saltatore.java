package SaltoConLastaaaa;

import java.util.concurrent.TimeUnit;

public class Saltatore extends Thread{
    private Gara g;
    private final int numero;
    public Saltatore(Gara gara, int i) {
        g = gara;
        numero = i;
    }

    public int getNumero() {
        return numero;
    }

    private float altezza;
    public void setAltezza(float altezza){
        this.altezza = altezza;
    }

    public float getAltezza(){
        return altezza;
    }

    public void run(){
        try {
            g.inizio(this);
            System.out.println("Posizione temporanea per "+numero+": "+g.arrivo(this));
        }catch (InterruptedException e){}
    }
}
