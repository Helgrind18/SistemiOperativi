package Pizzeriaaaaa;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PizzeriaLC extends Pizzeria{
    private Lock l = new ReentrantLock();
    private Condition possoMangiare = l.newCondition();
    private Condition possoPreparare = l.newCondition();
    private boolean prepara;
    private boolean mangiate;
    private Condition possoEntrare = l.newCondition();
    private List<Thread> codaFuori = new LinkedList<>();

    @Override
    protected void mangiaPizza() throws InterruptedException {
        l.lock();
        try {
            codaFuori.addLast(Thread.currentThread());
            while(!possoEntrare()){
                possoEntrare.await();
            }
            System.out.println("Entra il primo della coda fuori "+codaFuori.getFirst().getName());
            codaFuori.removeFirst();
            personeAttuali++;
            if(personeAttuali == maxPersone){
                System.out.println("Ci sono tutti, allora permetto al pizzaiolo di preparare");
                prepara = true;
                possoPreparare.signal();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoEntrare() {
        return personeAttuali < maxPersone && codaFuori.getFirst().equals(Thread.currentThread());
    }
    private Random random = new Random();
    private final int minAttesa = 1;
    private final int maxAttesa = 2;
    @Override
    protected void pizzaMangiata() throws InterruptedException {
        l.lock();
        try {
            while(!mangiate){
                possoMangiare.await();
            }
            TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa+1)+minAttesa));
            System.out.println("Un cliente mangia la pizza e se ne va");
            personeAttuali--;
            if(personeAttuali == 0){
                System.out.println("Tutti i clienti sono usciti, permetto ad altri clienti di entrare");
                mangiate = false;
                possoEntrare.signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void preparaPizza() throws InterruptedException {
        l.lock();
        try {
            while(!possoPreparare()){
                possoPreparare.await();
            }
            prepara = false;
            System.out.println("Il pizzaiolo prepara la pizza");
        }finally {
            l.unlock();
        }
    }

    private boolean possoPreparare() {
        return prepara;
    }

    @Override
    protected void pizzaPronta() throws InterruptedException {
        l.lock();
        try {
            mangiate = true;
            System.out.println("Adesso servo la pizza");
            possoMangiare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Pizzeria p = new PizzeriaLC();
        p.test(10);
    }
}
