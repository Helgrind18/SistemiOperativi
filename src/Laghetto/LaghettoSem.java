package Laghetto;

import java.util.concurrent.Semaphore;

public class LaghettoSem extends Laghetto {
    private Semaphore mutex = new Semaphore(1);
    private Semaphore[] permessi = {new Semaphore(pescatori), new Semaphore(addetti)};
    private Semaphore[] fine = {new Semaphore(0), new Semaphore(0)};
    private int[] persone = {0, 0};

    @Override
    protected void inizia(int t) throws InterruptedException {
        permessi[t].acquire();
        mutex.acquire();
        if (persone[1 - t] == 0) {
            persone[t]++;
            if (t == 1) {
                if (pesciAttuali < maxPesci - 10) {
                    pesciAttuali += 10;
                } else {
                    pesciAttuali = maxPesci;
                }
                fine[t].release();
            } else {
                if (pesciAttuali < minPesci) {
                    fine[t].release();
                } else {
                    pesciAttuali--;
                    fine[t].release();
                }

            }
        }
        mutex.release();
    }

    @Override
    protected void finisci(int t) throws InterruptedException {
        fine[t].acquire();
        mutex.acquire();
        persone[t]--;
        mutex.release();
        if (persone[t] == 0) {
            permessi[1 - t].release();
        } else {
            permessi[t].release();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Laghetto l = new LaghettoSem();
        l.test();
    }
}
