package Piastrellista;

import java.util.Arrays;
import java.util.concurrent.Semaphore;

public class PavimentoSem extends Pavimento{
    private Semaphore[][] possoIncollare;
    private Semaphore[][] possoPiazzare;
    private boolean [][]mattonellaPresente;
    private Semaphore mutex = new Semaphore(0);
    public PavimentoSem(){

        possoIncollare = new Semaphore[base][altezza];
        possoPiazzare = new Semaphore[base][altezza];
        mattonellaPresente = new boolean[base][altezza];
        for (int i = 0; i < altezza; i++) {
            possoIncollare[0][i] = new Semaphore(1);
            possoPiazzare[0][i] = new Semaphore(0);
        }
        for (int i = 1; i < base; i++) {
            for (int j = 0; j < altezza; j++) {
                possoIncollare[i][j] = new Semaphore(0);
                possoPiazzare[i][j] = new Semaphore(0);
            }
        }
        for (int i = 0; i < possoPiazzare.length; i++) {
            for (int j = 0; j < possoPiazzare[i].length; j++) {
                System.out.print(possoIncollare[i][j].availablePermits());
            }
            System.out.println();
        }
    }
    @Override
    public String inizia(int T) throws InterruptedException {
        Piastrellista p = (Piastrellista) Thread.currentThread();
        System.out.println(p.getRigheCompletate()+" "+p.getColonna());
        String inizio = null;
        if(T == 0){
            possoIncollare[p.getRigheCompletate()][p.getColonna()].acquire();
            inizio = "B_"+p.getRigheCompletate()+"_"+p.getColonna();
            mutex.release();
            return inizio;
        }
        possoPiazzare[p.getRigheCompletate()][p.getColonna()].acquire();
        inizio = "B_"+p.getRigheCompletate()+"_"+p.getColonna();
        if(p.getRigheCompletate() == base){
            return null;
        }
        mutex.release();
        return inizio;
    }

    @Override
    public void finisci(int T, String b) throws InterruptedException {
        mutex.acquire();
        if(b == null){
            return;
        }
        Piastrellista p = (Piastrellista) Thread.currentThread();
        if(T == 0){
            possoPiazzare[p.getRigheCompletate()][p.getColonna()].release();
            return;
        }
        p.setRigheCompletate(p.getRigheCompletate()+1);
        possoIncollare[p.getRigheCompletate()][p.getColonna()].release();
    }

    public static void main(String[] args) throws InterruptedException {
        Pavimento p = new PavimentoSem();
        p.test(8,8);
    }
}
