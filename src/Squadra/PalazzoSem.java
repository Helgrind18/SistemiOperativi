package Squadra;

import javax.swing.*;
import java.util.concurrent.Semaphore;

public class PalazzoSem extends Palazzo {
    private Semaphore mutex = new Semaphore(1);
    private Semaphore[] inizioLavoro = new Semaphore[tipo.length];
    private Semaphore[] fineLavoro = new Semaphore[tipo.length];
    private boolean prossimoPiano, rifaiPulizia, rifaiPiano;

    public PalazzoSem() {
        inizioLavoro[0] = new Semaphore(1);
        for (int i = 1; i < inizioLavoro.length; i++) {
            inizioLavoro[i] = new Semaphore(0);
        }
        for (int i = 0; i < tipo.length; i++) {
            fineLavoro[i] = new Semaphore(0);
        }
    }

    @Override
    protected void start(int t) throws InterruptedException {
        inizioLavoro[t].acquire();
        Squadra s = (Squadra) Thread.currentThread();
        System.out.println("La squadra di tipo " + t + " ha iniziato il lavoro sul piano " + pianoAttuale);
        if (t == 2) {
            int pr = s.generaProbabilita();
            System.out.println("Probabilità " + pr);
            mutex.acquire();
            if (pr <= 80) {
                System.out.println("Tutto corretto");
                prossimoPiano = true;
            }
            if (81 <= pr && pr <= 89) {
                System.out.println("Tocca rifare la pulizia");
                rifaiPulizia = true;
            }
            if (pr > 89) {
                System.out.println("Tocca rifare il piano ");
                rifaiPiano = true;
            }
            mutex.release();
        }
        fineLavoro[t].release();
    }

    @Override
    protected void end(int t) throws InterruptedException {
        fineLavoro[t].acquire();
        System.out.println("La squadra di tipo " + t + " ha terminato il lavoro sul piano " + pianoAttuale);
        if (t == 2) {
            mutex.acquire();
            if (prossimoPiano) {
                prossimoPiano = false;
                pianoAttuale++;
                inizioLavoro[0].release();
            }
            if (rifaiPulizia) {
                rifaiPulizia = false;
                inizioLavoro[1].release();
            }
            if(rifaiPiano){
                rifaiPiano = false;
                inizioLavoro[0].release();
            }
            mutex.release();
        }
        else{
            inizioLavoro[(t + 1) % tipo.length].release();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Palazzo p = new PalazzoSem();
        p.test();
    }
}
