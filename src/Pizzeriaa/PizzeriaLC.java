package Pizzeriaa;

import org.w3c.dom.ls.LSOutput;

import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PizzeriaLC extends Pizzeria{
    private Lock l = new ReentrantLock();
    private Condition possoEntrare = l.newCondition();
    private Condition possoMangiare = l.newCondition();
    private Condition possoPreparare = l.newCondition();
    private Condition possoServire = l.newCondition();
    private LinkedList<Thread> codaFuori = new LinkedList<>();
    private boolean possoServirePizza = false;
    private boolean possoMangiarePizza = false;
    private boolean possoPrepararePizza = false;
    @Override
    public void entra() throws InterruptedException {
        l.lock();
        try {
            codaFuori.addLast(Thread.currentThread());
            while(personeAttuali == maxPersoneASedere || !codaFuori.getFirst().equals(Thread.currentThread())){
                System.out.println("Persone attuali  = "+personeAttuali+"  codaFuori.getFirst().equals(Thread.currentThread()  "+codaFuori.getFirst().equals(Thread.currentThread()));
                possoEntrare.await();
            }
            System.out.println(codaFuori.removeFirst().getName());
            personeAttuali++;
            if(personeAttuali == maxPersoneASedere){
                System.out.println("Ci sono tutti, sveglio il pizzaiolo");
                possoPrepararePizza = true;
                possoPreparare.signal(); // un singolo pizzaiolo esiste
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    public void mangiaPizza() throws InterruptedException {
        l.lock();
        try {
            while(!possoMangiarePizza){
                possoMangiare.await();
            }
            System.out.println("Il cliente "+ Thread.currentThread().getName()+" mangia la pizza");
            personeAttuali--;
            if(personeAttuali == 0){
                System.out.println("Tutti i clienti se ne sono andati, sblocco gli altri "+ codaFuori);
                possoMangiarePizza = false;
                possoEntrare.signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    public void preparaPizza() throws InterruptedException {
        l.lock();
        try {
            while(!possoPrepararePizza){
                possoPreparare.await();
            }
            possoPrepararePizza = false;
            possoServirePizza = true;
            possoServire.signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void serviPizza() throws InterruptedException {
        l.lock();
        try {
            while(!possoServirePizza){
                possoServire.await();
            }
            possoServirePizza = false;
            possoMangiarePizza = true;
            possoMangiare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Pizzeria p  = new PizzeriaLC();
        p.test(25);
    }
}
