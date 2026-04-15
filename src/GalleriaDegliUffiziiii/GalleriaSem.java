package GalleriaDegliUffiziiii;

import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class GalleriaSem extends Galleria {
    private Semaphore permessiEntrata = new Semaphore(super.maxVisitatori);
    private Semaphore [] attesa = new Semaphore[super.numGuide];
    private Semaphore [] possoIniziare = new Semaphore[super.numGuide];
    private Semaphore [] possoUscire = new Semaphore[super.numGuide];
    private Semaphore mutex = new Semaphore(1);
    private final int numSale = 3;
    private final int maxPersonePerSala = 60;
    private Semaphore [] sale = new Semaphore[numSale];
    public GalleriaSem() {
        for (int i = 0; i < numGuide; i++) {
            attesa[i] = new Semaphore(1);
            possoIniziare[i] = new Semaphore(0,true);
            possoUscire[i] = new Semaphore(0);
        }
        for (int i = 0; i < numSale; i++) {
            sale[i] = new Semaphore(maxPersonePerSala);
        }
    }

    @Override
    protected void iniziaVisita(int lingua) throws InterruptedException {
        permessiEntrata.acquire();
        possoIniziare[lingua].acquire();
        mutex.acquire();
        super.visitatoriAttuali[lingua]++;
        //System.out.println("Entra un visitatore per la lingua "+lingua+" --> "+ visitatoriAttuali[lingua]);
        if(visitatoriAttuali[lingua] == maxVisitatoriPerGuida){
            System.out.println("Ci sono tutti i visitatori per la lingua "+lingua);
        }
        mutex.release();
        return;
    }

    @Override
    protected void esci(int lingua) throws InterruptedException {
        possoUscire[lingua].acquire();
        //System.out.println("Esce una persona per la lingua "+lingua);
        permessiEntrata.release();
        mutex.acquire();
        visitatoriAttuali[lingua]--;
        if(visitatoriAttuali[lingua] == 0){
            System.out.println("Sono usciti tutti i visitatori per la lingua "+lingua);
            attesa[lingua].release();
        }
        mutex.release();

    }
    private Random random = new Random();
    private final int minAttesa = 2;
    private final int maxAttesa = 3;
    @Override
    protected void attendiVisitatori(int lingua) throws InterruptedException {
        attesa[lingua].acquire();
        System.out.println("La guida "+ lingua+ " permette ai visitatori di entrare e si mette in attesa");
        possoIniziare[lingua].release(maxVisitatoriPerGuida);
        TimeUnit.SECONDS.sleep(3);
        System.out.println("La guida "+lingua+" ha atteso la formazione del gruppo, parte con questo gruppo --> "+visitatoriAttuali[lingua]);
        mutex.acquire();
        if(visitatoriAttuali[lingua] != maxVisitatoriPerGuida){
            possoIniziare[lingua].acquire(maxVisitatoriPerGuida-visitatoriAttuali[lingua]); // passato il tempo di attesa per la guida, non permetto ad altri visitatori di entrare
        }
        mutex.release();
        System.out.println("Inizia il giro per la guida "+lingua);
        //Considero ora la variante
        for (int i = 0; i < numSale; i++) {
            sale[i].acquire(visitatoriAttuali[lingua]); // se non riesce a prendere i permessi si sospende
            System.out.println("La guida "+lingua+" accede alla sala "+i);
            TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
            sale[i].release(visitatoriAttuali[lingua]);
        }
    }

    @Override
    protected void terminaVisita(int lingua) throws InterruptedException {
        System.out.println("Termina il giro per la guida "+lingua);
        possoUscire[lingua].release(visitatoriAttuali[lingua]);
    }

    public static void main(String[] args) {
        Galleria g = new GalleriaSem();
        g.test(300,5);
    }
}
