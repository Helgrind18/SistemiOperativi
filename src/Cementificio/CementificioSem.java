package Cementificio;

import java.util.concurrent.Semaphore;

public class CementificioSem extends Cementificio{
    private Semaphore possoEntrare = new Semaphore(N,true);
    private Semaphore inizioRifornimento = new Semaphore(0);
    private Semaphore prelevaSacchi = new Semaphore(P);
    private int sacchiAttuali = P;
    private Semaphore mutex = new Semaphore(1);
    @Override
    protected void entra() throws InterruptedException {
        possoEntrare.acquire();
        System.out.println("Entra un cliente "+Thread.currentThread().getName());
    }

    @Override
    protected void esci() {
        System.out.println("Esce il cliente "+Thread.currentThread().getName());
        possoEntrare.release();
    }

    @Override
    protected void preleva() throws InterruptedException {
        prelevaSacchi.acquire();
        mutex.acquire();
        sacchiAttuali --;
        System.out.println("Il cliente "+Thread.currentThread().getName()+" preleva");
        if(sacchiAttuali == 0){
            System.out.println("Occorre rifornire");
            mutex.release();
            inizioRifornimento.release();
            return;
        }
        mutex.release();
    }

    @Override
    protected void iniziaRifornimento() throws InterruptedException {
        inizioRifornimento.acquire();
        System.out.println("L'addetto inizia a rifornire");
    }

    @Override
    protected void terminaRifornimento() throws InterruptedException {
        mutex.acquire();
        sacchiAttuali = P;
        System.out.println("L'addetto ha terminato di rifornire");
        mutex.release();
        prelevaSacchi.release(P);
    }

    public static void main(String[] args) {
        Cementificio c = new CementificioSem();
        c.test(20);
    }
}
