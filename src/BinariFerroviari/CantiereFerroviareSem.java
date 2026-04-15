package BinariFerroviari;

import java.util.concurrent.Semaphore;

public class CantiereFerroviareSem extends CantiereFerroviarioA{

    //private Semaphore mutex = new Semaphore(1);
    private Semaphore [] possoLavorare = {new Semaphore(numBinari), new Semaphore(0)};
    private Semaphore [] possoTerminare = {new Semaphore(0), new Semaphore(0)};

    @Override
    public void lavora(int t) throws InterruptedException {
        possoLavorare[t].acquire();
        System.out.println("Inizio il lavoro di tipo "+t);
        possoTerminare[t].release();
    }

    public void termina(int t) throws InterruptedException {
        possoTerminare[t].acquire();
        System.out.println("Operaio "+t+ " ha finito");
        possoLavorare[1-t].release();
    }

    public static void main(String[] args) throws InterruptedException {
        CantiereFerroviarioA cnt = new CantiereFerroviareSem();
        cnt.test(4,4);
    }
}
