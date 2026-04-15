package Palazzo;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class PalazzoSem extends Palazzo {
    private Semaphore mutex = new Semaphore(1);
    private Semaphore[] possoLavorare = new Semaphore[numSquadre];


    public PalazzoSem() {
        possoLavorare[0] = new Semaphore(1);
        for (int i = 1; i < possoLavorare.length; i++) {
            possoLavorare[i] = new Semaphore(0);
        }
    }

    private Random random = new Random();

    @Override
    protected void start(int t) throws InterruptedException {
        possoLavorare[t].acquire();
    }

    @Override
    protected void end(int t) throws InterruptedException {
        if (t == 2) {
            int prob = random.nextInt(101);
            System.out.println("La probabilità è "+prob);
            if (prob <= 80) {
                mutex.acquire();
                System.out.println("Il piano " + pianoAttuale + " è stato correttamente completato");
                pianoAttuale++;
                possoLavorare[0].release();
                mutex.release();
                return;
            }
            if (81 <= prob && prob <= 89) {
                System.out.println("Bisogna rifare l'operazione di tipo 1");
                possoLavorare[1].release();
                return;
            }
            System.out.println("Bisogna rifare l'operazione di tipo 0");
            possoLavorare[0].release();
            return;
        }
        System.out.println("Ho finito un lavoro di tipo "+t+" sul piano "+pianoAttuale);
        possoLavorare[t+1].release();
    }

    public static void main(String[] args) {
        Palazzo p = new PalazzoSem();
        p.test(3);
    }
}
