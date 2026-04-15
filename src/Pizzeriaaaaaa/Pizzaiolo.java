package Pizzeriaaaaaa;

import java.util.concurrent.TimeUnit;

public class Pizzaiolo extends Thread{
    private Pizzeria p;
    public Pizzaiolo(Pizzeria pizzeria) {
        p = pizzeria;
    }

    @Override
    public void run() {
        try {
            while (true){
                p.preparaPizza();
                TimeUnit.SECONDS.sleep(5);
                p.serviPizza();
            }
        }catch (InterruptedException e){}
    }
}
