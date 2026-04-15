package GalleriaDegliUffiziiiii;

import java.awt.datatransfer.FlavorListener;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class GalleriaSem extends GalleriaDegliUffizi{
    private final int maxVisitatori = 200;
    private final int maxPersonePerFila = 30;
    private int [] personeAttuali = new int[numGuide];
    private Semaphore permessiEntrata = new Semaphore(maxVisitatori);
    private Semaphore [] attendiVisitatori = new Semaphore[super.numGuide];
    private Semaphore [] possoIniziareVisita = new Semaphore[numGuide];
    private Semaphore [] possoUscire = new Semaphore[numGuide];
    private Semaphore mutex = new Semaphore(1);

    public GalleriaSem() {
        for (int i = 0; i < numGuide; i++) {
            attendiVisitatori[i] = new Semaphore(1);
            possoIniziareVisita[i] = new Semaphore(0,true);
            possoUscire[i] = new Semaphore(0);
        }
    }

    @Override
    protected void iniziaVisita(int lingua) throws InterruptedException {
        permessiEntrata.acquire();
        possoIniziareVisita[lingua].acquire();
        mutex.acquire();
        personeAttuali[lingua]++;
        System.out.println("Entra una persona per la lingua "+lingua+" --> "+personeAttuali[lingua]);
        mutex.release();
    }

    @Override
    protected void esci(int lingua) throws InterruptedException {
        possoUscire[lingua].acquire();
        mutex.acquire();
        personeAttuali[lingua]--;
        //System.out.println("Esce una persona per la lingua "+lingua+" --> "+personeAttuali[lingua]);
        if(personeAttuali[lingua] == 0) {
            System.out.println("Sono usciti tutti dalla coda "+lingua);
            attendiVisitatori[lingua].release();
        }
        mutex.release();
        permessiEntrata.release();
    }

    @Override
    protected void attendiVisitatori(int lingua) throws InterruptedException {
        attendiVisitatori[lingua].acquire();
        System.out.println("La guida "+lingua+" rilascia i permessi per far entrare le persone nella coda");
        possoIniziareVisita[lingua].release(maxPersonePerFila);
        TimeUnit.SECONDS.sleep(3);
        mutex.acquire();
        System.out.println("Ora la guida "+lingua+" inizia con "+personeAttuali[lingua]);
        if(personeAttuali[lingua] != maxPersonePerFila){
            possoIniziareVisita[lingua].acquire(maxPersonePerFila-personeAttuali[lingua]);
        }
        mutex.release();
    }

    @Override
    protected void terminaVisita(int lingua) throws InterruptedException {
        System.out.println("Nella coda della guida "+lingua+" ci sono --> "+personeAttuali[lingua]);
        mutex.acquire();
        possoUscire[lingua].release(personeAttuali[lingua]);
        mutex.release();
    }

    public static void main(String[] args) throws InterruptedException{
        GalleriaDegliUffizi g = new GalleriaSem();
        g.test(5,300);
    }
}
