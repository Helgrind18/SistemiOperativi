package Pizzeriaaa;

import java.util.concurrent.Semaphore;

public class PizzeriaSem extends Pizzeria{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore possoMangiare = new Semaphore(5);
    private Semaphore possoPreparare = new Semaphore(0);
    private Semaphore hoFinitoDiMangiare = new Semaphore(0);
    private Semaphore possoServire = new Semaphore(0);

    @Override
    public void mangiaPizza() throws InterruptedException {
        possoMangiare.acquire();
        mutex.acquire();
        personeAttuali++;
        if(personeAttuali == maxPersone){
            System.out.println("Ci siamo tutti, sveglio il pizzaiolo");
            possoPreparare.release();
        }
        mutex.release();
    }

    @Override
    public void pizzaMangiata() throws InterruptedException {
        hoFinitoDiMangiare.acquire();
        mutex.acquire();
        personeAttuali--;
        System.out.println("Esce un cliente ");
        if(personeAttuali == 0){
            System.out.println("Sono usciti tutti ");
            possoMangiare.release(maxPersone);
        }
        mutex.release();
    }

    @Override
    public void preparaPizza() throws InterruptedException {
        possoPreparare.acquire();
        possoServire.release();
    }

    @Override
    public void pizzaPronta() throws InterruptedException {
        possoServire.acquire();
        hoFinitoDiMangiare.release(maxPersone);
    }

    public static void main(String[] args) throws InterruptedException{
        Pizzeria p = new PizzeriaSem();
        p.test(25);
    }
}
