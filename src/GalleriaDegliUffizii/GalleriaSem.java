package GalleriaDegliUffizii;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class GalleriaSem extends Galleria {
    private Semaphore[] guidaAttende = new Semaphore[super.guide];
    private Semaphore[] visitatoreInizia = new Semaphore[super.guide];
    private Semaphore[] visitatoreTermina = new Semaphore[super.guide];
    private int[] visitatoriAttuali = new int[super.guide];
    private Semaphore[] mutex = new Semaphore[super.guide];
    private Semaphore permessi = new Semaphore(200,true);

    private Semaphore [] sale = {new Semaphore(60), new Semaphore(60), new Semaphore(60)};
    public GalleriaSem() {
        for (int i = 0; i < super.guide; i++) {
            guidaAttende[i] = new Semaphore(1);
            visitatoreInizia[i] = new Semaphore(0, true);
            visitatoreTermina[i] = new Semaphore(0);
            mutex[i] = new Semaphore(1);
        }
    }


    @Override
    protected void iniziaVisita(int lingua) throws InterruptedException {
        visitatoreInizia[lingua].acquire();
        mutex[lingua].acquire();
        visitatoriAttuali[lingua]++;
        System.out.println("Entra un visitatore di tipo " + lingua + " --> " + visitatoriAttuali[lingua]);
        mutex[lingua].release();
    }

    @Override
    protected void esci(int lingua) throws InterruptedException {
        visitatoreTermina[lingua].acquire();
        mutex[lingua].acquire();
        visitatoriAttuali[lingua]--;
        System.out.println("Ora esce un visitatore di tipo " + lingua + " --> " + visitatoriAttuali[lingua]);
        if (visitatoriAttuali[lingua] == 0) {
            System.out.println("Tutti i visitatori di tipo " + lingua + " sono usciti, ora sblocco la lingua ");
            guidaAttende[lingua].release();
        }
        mutex[lingua].release();
    }

    @Override
    protected void attendiVisitatori(int lingua) throws InterruptedException {
        guidaAttende[lingua].acquire();
        System.out.println("La guida " + lingua + " attende la formazione del suo gruppo ");
        visitatoreInizia[lingua].release(maxVisitatori);
        TimeUnit.SECONDS.sleep(5);
        mutex[lingua].acquire();
        System.out.println("La guida "+lingua+" ha finito di aspettare la formazione del gruppo, al suo interno ci sono " + visitatoriAttuali[lingua]);
        if (visitatoriAttuali[lingua] != maxVisitatori) {
            visitatoreInizia[lingua].acquire(maxVisitatori - visitatoriAttuali[lingua]);
        }
        mutex[lingua].release();
    }

    @Override
    protected void terminaVisita(int lingua) throws InterruptedException {
        System.out.println("La guida " + lingua + " ha terminato il suo giro, ora sblocco le persone che erano nel mio turno --> " + visitatoriAttuali[lingua]);
        visitatoreTermina[lingua].release(visitatoriAttuali[lingua]);
    }

    public static void main(String[] args) throws InterruptedException {
        Galleria g = new GalleriaSem();
        g.test(5, 300);
    }
}
