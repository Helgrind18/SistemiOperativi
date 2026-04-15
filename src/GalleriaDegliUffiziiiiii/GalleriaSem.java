package GalleriaDegliUffiziiiiii;

import java.util.LinkedList;
import java.util.concurrent.Semaphore;

public class GalleriaSem extends Galleria{
    private Semaphore [] entrataGuide = new Semaphore[numeroGuide];
    private Semaphore [] uscitaGuide = new Semaphore[numeroGuide];
    private Semaphore [] inizioTour = new Semaphore[numeroGuide];
    private Semaphore [] fineTour = new Semaphore[numeroGuide];
    private Semaphore entrataGalleria = new Semaphore(200,true);
    private LinkedList<Thread> [] gruppi = new LinkedList[numeroGuide];
    private Semaphore mutex = new Semaphore(1);
    private int personeRimanenti = 0;
    public GalleriaSem(int persone) {
        personeRimanenti = persone;
        for (int i = 0; i < entrataGuide.length; i++) {
            entrataGuide[i] = new Semaphore(super.maxPersoneGuida,true);
            inizioTour[i] = new Semaphore(0);
        }
        for (int i = 0; i < entrataGuide.length; i++) {
            uscitaGuide[i] = new Semaphore(0);
            fineTour[i] = new Semaphore(0);
        }
        for (int i = 0; i < gruppi.length; i++) {
            gruppi[i] = new LinkedList<>();
        }
    }
    @Override
    public void iniziaVisita(int lingua) throws InterruptedException {
        entrataGalleria.acquire();
        entrataGuide[lingua].acquire();
        mutex.acquire();
        gruppi[lingua].addLast(Thread.currentThread());
        super.cntppl[lingua]--;
        System.out.println("super.cntppl["+lingua+"] = "+super.cntppl[lingua]);
        if(gruppi[lingua].size() == maxPersoneGuida){
            System.out.println("La visita può iniziare per la coda "+lingua+" gruppi["+lingua+"] = "+gruppi[lingua]);
            System.out.println(gruppi[lingua].size());
            inizioTour[lingua].release();
        }
        else if(super.cntppl[lingua] <= maxPersoneGuida){
            System.out.println("La visita può iniziare IN MODO ANTICIPATO per la coda "+lingua+" gruppi["+lingua+"] = "+gruppi[lingua]);
            System.out.println(gruppi[lingua].size());
            inizioTour[lingua].release();
        }
        mutex.release();
    }

    @Override
    public void esci(int lingua) throws InterruptedException {
        uscitaGuide[lingua].acquire();
        mutex.acquire();
        //ystem.out.println("Qui con guida "+lingua);
        gruppi[lingua].removeFirst();
        if(gruppi[lingua].isEmpty() && super.cntppl[lingua] != 0){
            entrataGalleria.release(maxPersoneGuida);
            entrataGuide[lingua].release(maxPersoneGuida);
        }
        mutex.release();
    }

    @Override
    public void attendiVisitatori(int lingua) throws InterruptedException {
        inizioTour[lingua].acquire();
        System.out.println("Inizio la visita con la guida "+lingua);
        fineTour[lingua].release();
    }

    @Override
    public void terminaVisita(int lingua) throws InterruptedException {
        fineTour[lingua].acquire();
        System.out.println("La visita è terminata per la coda "+lingua+" gruppi["+lingua+"] = "+gruppi[lingua]);
        System.out.println("Ora la guida "+lingua+" si riposa");
        uscitaGuide[lingua].release(gruppi[lingua].size());
    }

    public static void main(String[] args)  throws InterruptedException{
        Galleria g = new GalleriaSem(300);
        g.test(300);
    }
}
