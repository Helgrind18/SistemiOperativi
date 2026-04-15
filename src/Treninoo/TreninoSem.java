package Treninoo;

import java.util.concurrent.Semaphore;

public class TreninoSem extends Trenino {
    private Semaphore mutex = new Semaphore(1);
    private int index = 0;
    private int uscita = numCabine - 1;
    private int[] cabine = new int[super.numCabine];
    private int personeInFila = 0;
    private Semaphore possoSalire = new Semaphore(0);
    private Semaphore[] possoScendere = new Semaphore[numCabine];
    private Semaphore faccioScendere = new Semaphore(1);
    private Semaphore faccioSalire = new Semaphore(0);
    private Semaphore faccioScatto = new Semaphore(0);

    public TreninoSem() {
        for (int i = 0; i < numCabine; i++) {
            possoScendere[i] = new Semaphore(0);
        }
    }

    public static void main(String[] args) {
        Trenino t = new TreninoSem();
        t.test();
    }

    @Override
    protected void turSali() throws InterruptedException {
        mutex.acquire();
        personeInFila++;
        mutex.release();
        possoSalire.acquire();
        personeInFila--;
        System.out.println("Sale una persona");
        cabine[index]++;
        if (cabine[index] == maxPersonePerCabina) {
            System.out.println("Nella cabina ci sono tutti, permetto il movimento --> " + cabine[index]);
            mutex.release();
            faccioScatto.release();
        } else {
            //System.out.println("Ancora non ci siamo tutti, allora permetto la salita ad altri");
            mutex.release();
        }
    }

    @Override
    protected void turScendi() throws InterruptedException {
        possoScendere[uscita].acquire();
        mutex.acquire();
        cabine[uscita]--;
        System.out.println("Esce una persona dalla cabina " + uscita + " persone rimanenti = " + cabine[uscita]);
        if (cabine[uscita] == 0) {
            System.out.println("Sono usciti tutti dalla cabina " + uscita + " permetto all'addetto di farne salire altri ");
            mutex.release();
            faccioSalire.release();
        }
        mutex.release();

    }

    @Override
    protected void impFaiScendere() throws InterruptedException {
        faccioScendere.acquire();
        mutex.acquire();
        if (cabine[index] != 0) {
            System.out.println("Permetto ai turisti nella cabina " + index + " di scendere ");
            mutex.release();
            possoScendere[index].release(maxPersonePerCabina);
        } else {
            System.out.println("Nella cabina " + index + " non ci sono persone, le faccio salire");
            mutex.release();
            faccioSalire.release();
        }
    }

    @Override
    protected void impFaiSalire() throws InterruptedException {
        faccioSalire.acquire();
        mutex.acquire();
        if (personeInFila < maxPersonePerCabina) {
            System.out.println("Ancora non si è formato il numero minimo di persone " + personeInFila);
            mutex.release();
            faccioScatto.release();
        } else {
            System.out.println("Ho davanti a me il numero minimo di persone, le faccio salire");
            mutex.release();
            possoSalire.release(maxPersonePerCabina);
        }
    }

    @Override
    protected void impMuovi() throws InterruptedException {
        faccioScatto.acquire();
        System.out.println("Effettuo uno scatto");
        index = (index + 1) % cabine.length;
        uscita = (uscita + 1) % cabine.length;
        System.out.println("La prossima ad entrare sarà --> " + index);
        System.out.println("La prossima ad uscire sarà --> " + uscita);
        faccioScendere.release();
    }
}
