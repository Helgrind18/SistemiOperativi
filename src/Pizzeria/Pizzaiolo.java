package Pizzeria;

import java.util.concurrent.TimeUnit;

public class Pizzaiolo extends Thread{
    private Pizzeria p;
    public Pizzaiolo(Pizzeria pizzeria) {
        p = pizzeria;
    }

    @Override
    public void run() {
        try {
            while (true) {
                p.preparaPizza();
                System.out.println("Sto preparando la maxi - pizza");
                TimeUnit.MILLISECONDS.sleep(10);
                p.serviPizza();
            }
        }catch (InterruptedException e){}
    }
}
