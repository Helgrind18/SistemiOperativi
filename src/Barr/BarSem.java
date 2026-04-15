package Barr;

import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class BarSem extends Bar{
    private Semaphore mutex = new Semaphore(1);
    private int [] ordinazioni = new int[prezzi.length];
    private int personeAttuali = 0;
    private final int maxPersone = 5;
    private Semaphore possoPreparare = new Semaphore(0);
    private Semaphore possoBere = new Semaphore(0);
    private Semaphore possoPagare = new Semaphore(1,true);
    private Semaphore possoChiudere = new Semaphore(0);
    @Override
    protected void ordinaCocktail(int tipo) throws InterruptedException{
        mutex.acquire();
        personeAttuali++;
        ordinazioni[tipo]++;
        if(personeAttuali == maxPersone ){
            System.out.println("Tutti hanno ordinato --> "+ Arrays.toString(ordinazioni));
            mutex.release();
            possoPreparare.release();
            return;
        }
        mutex.release();
    }

    @Override
    protected void preparaCocktail() throws InterruptedException{
        possoPreparare.acquire();
        System.out.println("Il barman prepara i cocktail");
        TimeUnit.SECONDS.sleep(2);
        System.out.println("Ora li serve ai clienti per iniziare la consumazione");
        possoBere.release(personeAttuali);
    }

    @Override
    protected void beviEpaga(int tipo) throws InterruptedException{
        possoBere.acquire();
        System.out.println("Bevo un cocktail di tipo "+tipo);
        System.out.println("Adesso il cliente "+Thread.currentThread().getName()+" paga");
        possoPagare.acquire();
        mutex.acquire();
        incasso += prezzi[tipo];
        personeAttuali--;
        if(personeAttuali == 0){
            System.out.println("Tutti hanno bevuto, permetto al barman di chiudere");
            possoChiudere.release();
        }
        mutex.release();
        possoPagare.release();

    }

    @Override
    protected void chiudiBar() throws InterruptedException{
        possoChiudere.acquire();
        System.out.println("Chiudo il bar");
    }

    public static void main(String[] args) throws InterruptedException{
        Bar b = new BarSem();
        b.test(5);
    }
}
