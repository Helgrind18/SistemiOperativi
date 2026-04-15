package Museo;

import java.util.concurrent.Semaphore;

public class MuseoSem extends Museo{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore entraSA = new Semaphore(40,true);
    private Semaphore esciSA = new Semaphore(0);
    private Semaphore entraSD = new Semaphore(5,true);
    private Semaphore esciSD = new Semaphore(0);
    @Override
    public void visitaSA() throws InterruptedException {
        entraSA.acquire();
        System.out.println("Entra SA "+Thread.currentThread());
        esciSA.release();
    }

    @Override
    public void terminaVisitaSA() throws InterruptedException {
        esciSA.acquire();
        System.out.println(" Esce SA "+Thread.currentThread());
        entraSA.release();
    }

    @Override
    public void visitaSD() throws InterruptedException {
        entraSD.acquire();
        System.out.println("Entra SD "+Thread.currentThread());
        esciSD.release();
    }

    @Override
    public void terminaSD() throws InterruptedException {
        esciSD.acquire();
        System.out.println("Esce SD "+Thread.currentThread());
        entraSD.release();
    }

    public static void main(String[] args)throws InterruptedException {
        Museo m = new MuseoSem();
        m.test();
    }
}
