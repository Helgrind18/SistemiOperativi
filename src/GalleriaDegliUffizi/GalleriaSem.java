package GalleriaDegliUffizi;

import java.util.Arrays;
import java.util.concurrent.Semaphore;

public class GalleriaSem extends Galleria{
    private Semaphore mutex = new Semaphore(1); // modifica della sezione critica
    private Semaphore [] code = new Semaphore[numGuide]; // per gestire in ordine fifo l'entrata nella galleria
    private Semaphore possoEntrare = new Semaphore(maxPersoneGalleria);
    private Semaphore [] inizioTour = new Semaphore[numGuide];
    private Semaphore [] fineTour = new Semaphore[numGuide]; // serve alla guida i esima per segnalare ai visitatori che abbia finito il giro
    private Semaphore [] possoUscire = new Semaphore[numGuide]; // serve ai visitatori per farli sospendere
    public GalleriaSem(){
        for (int i = 0; i < code.length; i++) {
            code[i] = new Semaphore(maxPersonePerGuida,true);
            inizioTour[i] = new Semaphore(0);
            fineTour[i] = new Semaphore(0);
            possoUscire[i] = new Semaphore(0);
        }
    }
    @Override
    public void iniziaVisita(int lingua) throws InterruptedException {
        possoEntrare.acquire();
        code[lingua].acquire();
        mutex.acquire();
        personeAttualiPerGuida[lingua]++;
        personePerGuida[lingua]--;
        mutex.release();
        if(personeAttualiPerGuida[lingua] == maxPersonePerGuida|| (personePerGuida[lingua] == 0 && personeAttualiPerGuida[lingua] != 0)){
            inizioTour[lingua].release();
        }
    }

    @Override
    public void esci(int lingua) throws InterruptedException {
        possoUscire[lingua].acquire();
        mutex.acquire();
        personeAttualiPerGuida[lingua]--;
        mutex.release();
        code[lingua].release();
        possoEntrare.release();
    }

    @Override
    public void attendiVisitatori(int lingua) throws InterruptedException {
        inizioTour[lingua].acquire();
        System.out.println("Inizia il tour per la lingua "+lingua+" con "+ Arrays.toString(personeAttualiPerGuida) +" persone attuali ");
        System.out.println("Invece ci sono ancora "+ Arrays.toString(personePerGuida));
        fineTour[lingua].release();
    }

    @Override
    public void terminaVisita(int lingua) throws InterruptedException {
        fineTour[lingua].acquire();
        System.out.println("La visita per la guida "+lingua+" è terminata, ora si riposa");
        System.out.println(Arrays.toString(personePerGuida));
        possoUscire[lingua].release(personeAttualiPerGuida[lingua]);
    }

    public static void main(String[] args) throws InterruptedException{
        Galleria g = new GalleriaSem();
        g.test(300,5);
    }
}
