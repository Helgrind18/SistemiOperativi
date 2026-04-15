package Pizzeriaaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private Pizzeria p;
    private int tavoloAssociato=-1;
    public Cliente (Pizzeria p){
        this.p = p;
    }

    public int getTavoloAssociato() {
        return tavoloAssociato;
    }

    public void setTavoloAssociato(int tavoloAssociato) {
        this.tavoloAssociato = tavoloAssociato;
    }

    private Random random = new Random();
    private final int minAttesa = 2;
    private final int maxAttesa = 4;
    public void run(){
        try{
            p.entra();
            TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+1)+minAttesa);
            p.mangiaPizza();
        }catch (InterruptedException e){}
    }
}
