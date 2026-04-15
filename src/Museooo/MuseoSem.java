package Museooo;

import java.util.concurrent.Semaphore;

public class MuseoSem extends Museo{
    private Semaphore entraSA = new Semaphore(40,true);
    private Semaphore entraSD = new Semaphore(5,true);
    @Override
    protected void visitaSA() throws InterruptedException {
        entraSA.acquire();
        System.out.println("Entra una persona nella SA , possono ancora entrare --> "+entraSA.availablePermits());
    }

    @Override
    protected void terminaVisitaSA() throws InterruptedException {
        entraSA.release();
        System.out.println("ESCE una persona dalla SA. --> "+entraSA.availablePermits());
    }

    @Override
    protected void visitaSD() throws InterruptedException {
        entraSD.acquire();
        System.out.println("Entra una persona nella SD, possono ancora entrare --> "+entraSD.availablePermits());
    }

    @Override
    protected void terminaVisitaSD() throws InterruptedException {
        System.out.println("Esce una persona nella SD.");
        entraSD.release();
    }

    public static void main(String[] args) {
        Museo m = new MuseoSem();
        m.test();
    }
}
