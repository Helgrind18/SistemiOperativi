package Treninooo;

import javax.sound.midi.VoiceStatus;
import java.util.concurrent.Semaphore;

public class TreninoSem extends Trenino {
    private int cabinaAttuale = 0;
    private int personeInFila = 0;
    private final int maxPerCabina = 10;
    private Semaphore mutex = new Semaphore(1);
    private Semaphore puntoAccesso = new Semaphore(0);
    private int[] cabine = new int[numCabine];
    private Semaphore[] possoScendere = new Semaphore[numCabine];

    private Semaphore faccioSalire = new Semaphore(0);
    private Semaphore faccioScendere = new Semaphore(1);
    private Semaphore scatto = new Semaphore(0);

    public TreninoSem() {
        for (int i = 0; i < possoScendere.length; i++) {
            possoScendere[i] = new Semaphore(0);
        }
    }

    @Override
    protected void turSali() throws InterruptedException {
        mutex.acquire();
        personeInFila++;
        mutex.release();
        puntoAccesso.acquire();
        mutex.acquire();
        personeInFila--;
        cabine[cabinaAttuale]++;
        Turista t = (Turista) Thread.currentThread();
        t.setCabina(cabinaAttuale);
        if (cabine[cabinaAttuale] == maxPerCabina) {
            System.out.println("Ci sono tutti nella cabina " + cabinaAttuale + " permetto all'addetto di fare uno scatto");
            scatto.release();
        }
        mutex.release();
    }

    @Override
    protected void turScendi() throws InterruptedException {
        Turista t = (Turista) Thread.currentThread();
        possoScendere[t.getCabinaAssociata()].acquire();
        mutex.acquire();
        cabine[t.getCabinaAssociata()]--;
        System.out.println("Esce una persona dalla cabina " + t.getCabinaAssociata());
        if (cabine[t.getCabinaAssociata()] == 0) {
            System.out.println("Sono usciti tutti dalla cabina " + t.getCabinaAssociata());
            faccioSalire.release();
        }
        mutex.release();
    }

    @Override
    protected void impFaiScendere() throws InterruptedException {
        faccioScendere.acquire();
        mutex.acquire();
        if (cabine[cabinaAttuale] == maxPerCabina) {
            System.out.println("Faccio scendere la cabina " + cabinaAttuale);
            possoScendere[cabinaAttuale].release(maxPerCabina);
            mutex.release();
            return;
        }
        faccioSalire.release();
        mutex.release();
        return;
    }

    @Override
    protected void impFaiSalire() throws InterruptedException {
        faccioSalire.acquire();
        mutex.acquire();
        if (personeInFila < maxPerCabina) {
            System.out.println("Davanti a me ho " + personeInFila + " persone in fila, non sono necessarie a riempire una cabina, effettuo solo uno scatto");
            scatto.release();
            mutex.release();
            return;
        }
        System.out.println("Ci sono " + personeInFila + " persone in fila, permetto a 10 di queste di salire");
        puntoAccesso.release(maxPerCabina);
        mutex.release();
        return;

    }

    @Override
    protected void impMuovi() throws InterruptedException {
        scatto.acquire();
        mutex.acquire();
        cabinaAttuale = (cabinaAttuale+1) % cabine.length;
        System.out.println("Eseguo uno scatto, prossima cabina a uscire / entrare è "+cabinaAttuale);
        mutex.release();
        faccioScendere.release();
    }

    public static void main(String[] args) {
        Trenino t = new TreninoSem();
        t.test(530);
    }
}
