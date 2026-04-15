package Pistaaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Pilota extends Thread {
    private Pista p;
    private int eta;
    public Pilota(Pista pista, int i) {
        p = pista;
        eta = i;
    }

    public int getEta() {
        return eta;
    }
    private Random random = new Random();
    private final int minAttesa = 1;
    private final int maxAttesa = 2;
    @Override
    public void run() {
        try {
            p.noleggia();
            int giri = p.entraInPista();
            while(giri > 0){
                TimeUnit.SECONDS.sleep(1);
                giri--;
            }
            p.lasciaPista();
            p.riconsegna();
        }catch (InterruptedException e){}
    }
}
