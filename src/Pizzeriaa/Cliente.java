package Pizzeriaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread {
    private Pizzeria p;
    private final int minAttesa = 1;
    private final int maxAttesa = 2;
    private Random random = new Random();
    public Cliente(Pizzeria p){
        this.p = p;
    }
    public void run(){
        try {
            p.entra();
            p.mangiaPizza();
            TimeUnit.MILLISECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+1)+minAttesa);
        }catch (InterruptedException e){}
    }
}
