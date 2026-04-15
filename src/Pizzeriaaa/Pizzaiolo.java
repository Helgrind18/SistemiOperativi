package Pizzeriaaa;

import java.util.concurrent.TimeUnit;

public class Pizzaiolo extends Thread{
    private Pizzeria p;
    public Pizzaiolo(Pizzeria pizzeria) {
        p = pizzeria;
    }

    @Override
    public void run() {
        try {
            while(true){
                p.preparaPizza();
                System.out.println("Preparo la pizza");
                TimeUnit.SECONDS.sleep(3);
                System.out.println("Servo la pizza");
                p.pizzaPronta();
            }
        }catch (InterruptedException e){}
    }
}
