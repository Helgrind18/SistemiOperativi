package Pistaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Pilota extends Thread{
    private Pista p;
    private int eta;
    private int giri;
    public Pilota(Pista pista, int eta) {
        p = pista;
        this.eta = eta;
    }


    public int getGiri() {
        return giri;
    }

    public void setGiri(int giri) {
        this.giri = giri;
    }

    public int getEta() {
        return eta;
    }
    private boolean possoLasciarePista = false;

    public boolean isPossoLasciarePista() {
        return possoLasciarePista;
    }

    @Override
    public void run() {
        try {
            p.noleggia();
            giri = p.entraInPista();
            while(giri != 0){
                TimeUnit.SECONDS.sleep(1);
                giri--;
            }
            possoLasciarePista = true;
            p.lasciaPista();
            p.riconsegna();
        }catch (InterruptedException e){}
    }
}
