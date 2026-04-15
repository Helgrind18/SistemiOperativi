package Pizzeriaaa;

import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private Pizzeria p;
    public Cliente(Pizzeria pizzeria) {
        p = pizzeria;
    }

    @Override
    public void run() {
        try {
            p.mangiaPizza();
            TimeUnit.SECONDS.sleep(2);
            p.pizzaMangiata();
        }catch (InterruptedException e){}
    }
}
