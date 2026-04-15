package Pizzeriaaaaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private Pizzeria p;
    public Cliente(Pizzeria pizzeria) {
        p = pizzeria;
    }

    private Random random = new Random();
    private final int minTempo = 2;
    private final int maxTempo = 3;
    private int tavolo;

    public int getTavolo() {
        return tavolo;
    }

    public void setTavolo(int tavolo) {
        this.tavolo = tavolo;
    }

    @Override
    public void run() {
        try {
            p.entra();
            p.mangiaPizza();
            TimeUnit.SECONDS.sleep(random.nextInt(maxTempo-minTempo+1)+minTempo);
        }catch (InterruptedException e){}
    }
}
