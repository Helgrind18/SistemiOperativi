package Casello;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Veicolo extends Thread{
    private Casello c;
    private final int x;
    private Random random = new Random();
    private final int minKm  = 50;
    private final int maxKm = 100;

    public Veicolo(Casello casello) {
        c = casello;
        x = random.nextInt(maxKm-minKm+1)+minKm;
    }
    private int porta;

    public int getPorta() {
        return porta;
    }
    private final int minAttesa = 3;
    private final int maxAttesa = 6;

    public int getX() {
        return x;
    }

    @Override
    public void run() {
        try {
            System.out.println("Il veicolo "+Thread.currentThread().threadId()+" percorre "+x+"km");
            TimeUnit.SECONDS.sleep(2);
            porta = c.scegliPorta();
            c.paga();
            TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
        }catch (InterruptedException e){}
    }
}
