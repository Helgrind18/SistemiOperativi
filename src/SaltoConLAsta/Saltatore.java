package SaltoConLAsta;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Saltatore extends Thread{
    private Salto s;
    private float altezza;

    private int saltatore;
    private int minAttesa = 1;
    private int maxAttesa = 3;
    private float minAltezza = 4.5f;
    private float maxAltezza = 6.5f;
    private Random random = new Random();
    public Saltatore(Salto salto, int i) {
        s = salto;
        saltatore = i;
    }

    public float getAltezza() {
        return altezza;
    }

    public int getSaltatore() {
        return saltatore;
    }

    @Override
    public void run() {
        try {
            s.inizio(this);
           // TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa - minAttesa)+minAttesa)+1);
            altezza = random.nextFloat() * (maxAltezza - minAltezza) + minAltezza;
            s.arrivo(this);
        }catch (InterruptedException e){}
    }
}
