package Pizzeriaaaaaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private Pizzeria p;
    public Cliente(Pizzeria pizzeria) {
        p = pizzeria;
    }
    private Random random = new Random();
    private final int minAttesa = 5;
    private final int maxAttesa = 10;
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
        }catch (InterruptedException e){}
    }
}
