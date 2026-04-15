package Pizzeriaaaaa;

import java.util.concurrent.Semaphore;

public class PizzeriaSem extends Pizzeria{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore possoEntrare = new Semaphore(maxPersone,true);
    private Semaphore possoPreparare = new Semaphore(0);
    private Semaphore possoUscire = new Semaphore(0);
    @Override
    protected void mangiaPizza() throws InterruptedException {
        possoEntrare.acquire();
        System.out.println("Entra una persona");
        mutex.acquire();
        personeAttuali++;
        mutex.release();
        if(personeAttuali == maxPersone){
            System.out.println("Permetto al pizzaiolo di preparare la pizza");
            possoPreparare.release();
        }
    }

    @Override
    protected void pizzaMangiata() throws InterruptedException {
        possoUscire.acquire();
        System.out.println("Una persona mangia e se ne va");
        mutex.acquire();
        personeAttuali--;
        mutex.release();
        if(personeAttuali == 0){
            System.out.println("Tutti hanno mangiato e se ne sono andati, permetto alle persone di entrare");
            possoEntrare.release(maxPersone);
        }
    }

    @Override
    protected void preparaPizza() throws InterruptedException {
        possoPreparare.acquire();
        System.out.println("Preparo la pizza");
    }

    @Override
    protected void pizzaPronta() throws InterruptedException {
        System.out.println("La pizza è pronta, la servo");
        possoUscire.release(maxPersone);
    }

    public static void main(String[] args) {
        Pizzeria p = new PizzeriaSem();
        p.test(20);
    }
}
