package Pizzeriaaaaaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Pizzaiolo extends Thread{
    private Pizzeria p;
    public Pizzaiolo(Pizzeria pizzeria) {
        p = pizzeria;
    }

    private Random random = new Random();
    private final int tempoPreparazione = 1;
    @Override
    public void run() {
        try {
            while (true){
                p.preparaPizza();
                TimeUnit.SECONDS.sleep(tempoPreparazione);
                p.serviPizza();
            }
        }catch (InterruptedException e){}
    }
}
