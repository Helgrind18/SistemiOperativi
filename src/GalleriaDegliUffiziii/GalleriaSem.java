package GalleriaDegliUffiziii;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class GalleriaSem extends Galleria{

    private Semaphore mutex = new Semaphore(1);
    private Semaphore [] attesaGuide = new Semaphore[numGuide];
    private Semaphore [] inizioVisitatori = new Semaphore[numGuide];
    private Semaphore [] terminaVisitatori = new Semaphore[numGuide];

    private int [] personeInFila = new int[numGuide];
    private final int numSale = 3;
    private Semaphore [] visitaSala = new Semaphore[numSale];
    public GalleriaSem() {
        for (int i = 0; i < numGuide; i++) {
            attesaGuide[i] = new Semaphore(1);
            inizioVisitatori[i] = new Semaphore(0,true);
            terminaVisitatori[i] = new Semaphore(0);
        }
        for (int i = 0; i < numSale; i++) {
            visitaSala[i] = new Semaphore(60);
        }
    }

    @Override
    protected void iniziaVisita(int lingua) throws InterruptedException {
        inizioVisitatori[lingua].acquire();
        mutex.acquire();
        personeInFila[lingua]++;
        mutex.release();
    }

    @Override
    protected void esci(int lingua) throws InterruptedException {
        terminaVisitatori[lingua].acquire();
        mutex.acquire();
        personeInFila[lingua]--;
        //System.out.println("Esce una persona della lingua "+lingua+" persone rimanenti = "+personeInFila[lingua]);
        if(personeInFila[lingua] == 0){
            System.out.println("Sono usciti tutti, ora permetto alla lingua "+lingua+" di iniziare a lavorare");
            attesaGuide[lingua].release();
        }
        mutex.release();
    }

    @Override
    protected void attendiVisitatori(int lingua) throws InterruptedException {
        attesaGuide[lingua].acquire();
        System.out.println("La guida è arrivata "+lingua+" permette ai visitatori di entrare ");
        inizioVisitatori[lingua].release(maxVisitatoriPerGuida);
        TimeUnit.SECONDS.sleep(5);
        System.out.println("La guida "+lingua+" ha terminato di attendere, adesso inizia");
        mutex.acquire();
        if(personeInFila[lingua] != maxVisitatoriPerGuida){
            inizioVisitatori[lingua].acquire(maxVisitatoriPerGuida-personeInFila[lingua]);
        }
        mutex.release();
        for (int i = 0; i < numSale; i++) {
            visitaSala[i].acquire(personeInFila[lingua]);
            System.out.println("La guida "+lingua+" visita la sala "+i+" con "+personeInFila[lingua]);
            TimeUnit.SECONDS.sleep(5);
            System.out.println("La guida "+lingua+" ha visitato la sala "+i+" con "+personeInFila[lingua]);
            visitaSala[i].release(personeInFila[lingua]);
        }

    }


    @Override
    protected void terminaVisita(int lingua) throws InterruptedException {
        System.out.println("La guida "+lingua+" ha terminato la visita, adesso permette ai visitatori di uscire");
        terminaVisitatori[lingua].release(personeInFila[lingua]);
    }

    public static void main(String[] args) {
        Galleria g = new GalleriaSem();
        g.test();
    }
}
