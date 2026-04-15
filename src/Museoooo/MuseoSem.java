package Museoooo;

import java.util.concurrent.Semaphore;

public class MuseoSem extends Museo{
    private Semaphore entraSA = new Semaphore(maxSA,true);
    private Semaphore entraSD = new Semaphore(maxSD,true);
    private Semaphore mutex = new Semaphore(1);
    private int personeInFila;
    @Override
    protected void visitaSA() throws InterruptedException {
        entraSA.acquire();
        System.out.println("Entra SA");
    }

    @Override
    protected void terminaVisitaSA() throws InterruptedException{
        System.out.println("Esce SA");
        entraSA.release();
    }

    @Override
    protected void visitaSD() throws InterruptedException {
        entraSD.acquire();
        System.out.println("Entra SD");
        mutex.acquire();
        personeInFila++;
        mutex.release();
    }

    @Override
    protected void terminaVisitaSD() throws InterruptedException{
        System.out.println("Esce SD");
        entraSD.release();
        mutex.acquire();
        personeInFila--;
        if(personeInFila == 0){
            System.out.println("Sono uscite tutte e 5 le persone, permetto ad altri di entrare");
            entraSD.release(maxSD);
        }
        mutex.release();

    }

    public static void main(String[] args) {
        Museo m = new MuseoSem();
        m.test(100);
    }
}
