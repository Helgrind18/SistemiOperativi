package SalaTV;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SalaTVSem extends SalaTV{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore entraInSala = new Semaphore(maxPersone,true);
    private Random random = new Random();
    private Semaphore possoImpostare = new Semaphore(1);
    private Semaphore [] guarda = new Semaphore[numCanali];

    public SalaTVSem() {
        for (int i = 0; i < numCanali; i++) {
            guarda[i] = new Semaphore(0);
        }
    }

    @Override
    protected int sceglie() {
        return random.nextInt(numCanali);
    }

    @Override
    protected void entra(int scelta) throws InterruptedException {
        entraInSala.acquire();
        mutex.acquire();
        voglioGuardareCanale[scelta]++;
        if(canaleAttuale == -1 || canaleAttuale == scelta){
            System.out.println("La persona che è entrata riesce a guardare il canale "+scelta+" perchè "+canaleAttuale);
            canaleAttuale = scelta;
            voglioGuardareCanale[scelta]--;
            guarda[scelta].release();
            mutex.release();
            return;
        }
        System.out.println("La persona vuole guardare il canale "+scelta+" ma il canale attuale è "+canaleAttuale+" dunque ci sono "+ Arrays.toString(voglioGuardareCanale));
        mutex.release();
    }

    @Override
    protected void guarda(int scelta) throws InterruptedException {
        guarda[scelta].acquire();
        mutex.acquire();
        guardaCanale[scelta]++;
        mutex.release();
        System.out.println("La persona guarda il canale "+scelta);
        //TimeUnit.SECONDS.sleep(random.nextInt((5-3+1)+3));
    }

    @Override
    protected void esce(int scelta) throws InterruptedException {
        mutex.acquire();
        guardaCanale[scelta]--;
        mutex.release();
        System.out.println("La persona ha finito di guardare il canale "+scelta+" le persone che vogliono ancora guardare quel canale sono "+ guardaCanale[scelta]);
        if(guardaCanale[scelta] == 0){
            impostaCanale();
            guarda[canaleAttuale].release(voglioGuardareCanale[canaleAttuale]);
        }
        entraInSala.release();
    }

    private void impostaCanale() throws InterruptedException{
        int max = Integer.MIN_VALUE;
        int index = -1;
        System.out.println("L'ultima persona uscita deve impostare il canale del televisore in quello per cui è in attesa il maggior numero di persone --> "+ Arrays.toString(voglioGuardareCanale));
        possoImpostare.acquire();
        for (int i = 0; i < voglioGuardareCanale.length; i++) {
            if(max < voglioGuardareCanale[i]){
                max = voglioGuardareCanale[i];
                index = i;
            }
        }
        System.out.println("L'ultima persona uscita ha impostato il canale in "+index);
        canaleAttuale = index;
        possoImpostare.release();
    }

    public static void main(String[] args) throws InterruptedException{
        SalaTV s = new SalaTVSem();
        s.test(100);
    }
}
