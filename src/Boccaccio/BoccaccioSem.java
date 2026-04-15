package Boccaccio;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class BoccaccioSem extends Boccaccio {
    private Semaphore mutex = new Semaphore(1);
    private Semaphore possoRiempire = new Semaphore(0);
    private Semaphore possoPrendere = new Semaphore(1);

    @Override
    protected boolean prendi(int c) throws InterruptedException {
        possoPrendere.acquire();
        Bambino b = (Bambino) Thread.currentThread();
        if (caramelle[c] == 0) {
            possoPrendere.release();
            b.setPiange(false);
            return false;
        }
        possoPrendere.release();
        caramelle[c]--;
        return true;
    }

    @Override
    protected void piangi() throws InterruptedException {
        Bambino b = (Bambino) Thread.currentThread();
        mutex.acquire();
        bambiniChePiangono++;
        if (bambiniChePiangono >= lowerBound) {
            possoRiempire.release();
        }
        mutex.release();
    }

    @Override
    protected void riempi() throws InterruptedException {
        possoRiempire.acquire();
        possoPrendere.acquire();
        System.out.println("Riempio il boccaccio");
        for (int i = 0; i < caramelle.length; i++) {
            caramelle[i] = 3;
            numCaramelle+=3;
        }
        int rimanenti = maxCaramelle-numCaramelle;
        int qta = 0;
        for (int i = 0; i < caramelle.length; i++) {
               if(rimanenti == 0){
                   return;
               }
               qta = new Random().nextInt(rimanenti);
                System.out.println("Metto "+qta);
               caramelle[i] += qta;
               rimanenti-= qta;
        }
        possoPrendere.release();
    }

    public static void main(String[] args) throws InterruptedException{
        Boccaccio b = new BoccaccioSem();
        b.test(20);
    }
}
