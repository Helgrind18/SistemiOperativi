package Pizzeriaa;

import java.util.concurrent.TimeUnit;

public class Pizzaiolo extends Thread{
    private Pizzeria p;
    public Pizzaiolo(Pizzeria p) {
        this.p = p;
    }

    @Override
    public void run() {
        try {
            while(true){
                p.preparaPizza(); // si sospende finchè non ci sono tutti al tavolo
                System.out.println("Il pizzaiolo prepara la pizza");
              //  TimeUnit.SECONDS.sleep(2);
                p.serviPizza();
                System.out.println("Il pizzaiolo serve la pizza");
            }
        }catch (InterruptedException e){}
    }
}
