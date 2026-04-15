package SalaTvvv;

import java.util.Arrays;
import java.util.concurrent.Semaphore;

public class SalaTvSem extends SalaTv{
    private final int maxPersone = 30;
    private Semaphore possoEntrare = new Semaphore(maxPersone,true);
    private Semaphore [] guardaCanale = new Semaphore[numCanali+1];
    private int [] personeCanale = new int[numCanali+1];
    private Semaphore mutex = new Semaphore(1);
    private int personeDentro = 0;
    private int canaleAttuale = 0;

    public SalaTvSem() {
        for (int i = 0; i < guardaCanale.length; i++) {
            guardaCanale[i] = new Semaphore(0);
        }
    }

    @Override
    protected void entra() throws InterruptedException {
        possoEntrare.acquire();
        mutex.acquire();
        personeDentro++;
        Persona p = (Persona) Thread.currentThread();
        personeCanale[p.getCanale()]++;
        if (personeDentro == 1 || canaleAttuale == p.getCanale()){
            System.out.println("Entra una persona e prosegue la visione del canale "+p.getCanale());
            canaleAttuale = p.getCanale();
            mutex.release();
            return;
        }
        System.out.println("Entra una persona ma il canale attuale è "+canaleAttuale+" mentre il suo è "+p.getCanale());
        mutex.release();
        guardaCanale[p.getCanale()].acquire();
        System.out.println("Sono stato sbloccato, adesso guarderò il canale "+p.getCanale());
    }

    @Override
    protected void esce() throws InterruptedException {
        Persona p = (Persona) Thread.currentThread();
        System.out.println("Una persona che stava guardando il canale "+p.getCanale()+" esce");
        mutex.acquire();
        personeCanale[p.getCanale()]--;
        personeDentro--;
        if(personeCanale[p.getCanale()] == 0){
            System.out.println("Tutti quanti hanno terminato di vedere il canale "+canaleAttuale+" adesso cambio il canale in quello per cui è in attesa il maggior numero di persone --> "+ Arrays.toString(personeCanale));
            mutex.release();
            possoEntrare.release();
            cambiaCanale();
            return;
        }
        mutex.release();
        possoEntrare.release();
    }

    private void cambiaCanale() throws InterruptedException{
        mutex.acquire();
        int index = -1;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < personeCanale.length; i++) {
            if(personeCanale[i] > max){
                max = personeCanale[i];
                index = i;
            }
        }
        canaleAttuale = index;
        System.out.println("Il prossimo canale sarà "+canaleAttuale);
        guardaCanale[canaleAttuale].release(personeCanale[canaleAttuale]);
        mutex.release();
    }

    public static void main(String[] args) {
        SalaTv s = new SalaTvSem();
        s.test(100);
    }
}

