package Pizzeria;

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
    @Override
    public void run() {
        try {
            p.entra();
            p.mangiaPizza();
            TimeUnit.MILLISECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+minAttesa)+1);
            System.out.println("Il cliente esce");
        }catch (InterruptedException e){}
    }
}
