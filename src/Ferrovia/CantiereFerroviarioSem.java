package Ferrovia;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Semaphore;

public class CantiereFerroviarioSem extends Ferrovia{
    private boolean [] mettoTraversa = new boolean[M];
    private boolean [] mettoRotaia = new boolean[M];
    private Semaphore [] piazzoTraversa = new Semaphore[M];
    private Semaphore [] piazzoRotaia = new Semaphore[M];

    private Semaphore mutex = new Semaphore(1);
    public CantiereFerroviarioSem() {
        for (int i = 0; i < M; i++) {
            piazzoTraversa[i] = new Semaphore(1);
            piazzoRotaia[i] = new Semaphore(0);
        }
    }

    @Override
    protected void lavora(int t) throws InterruptedException {
        Operaio o = (Operaio) Thread.currentThread();
        if(!cercaRotaia(o,t)){
            if(t == 0){
                System.out.println("Non sono disponibili lavori di tipo "+t+" --> "+ Arrays.toString(mettoTraversa));
                piazzoTraversa[0].acquire();
                return;
            }
            if(t == 1){
                System.out.println("Non sono disponibili lavori di tipo "+t+" --> "+ Arrays.toString(mettoRotaia));
                piazzoRotaia[0].acquire();
                return;
            }
        }
        if(t == 0){
            piazzoTraversa[o.getIndex()].acquire();
            System.out.println("Inizio a piazzare una traversa sul blocco "+o.getIndex());
            return;
        }
        if(t == 1){
            piazzoRotaia[o.getIndex()].acquire();
            System.out.println("Inizio a piazzare una rotaia sul blocco "+o.getIndex());
            return;
        }
    }

    private boolean cercaRotaia(Operaio o, int tipo) throws InterruptedException {
        mutex.acquire();
        if(tipo == 0){
            for (int i = 0; i < mettoTraversa.length; i++) {
                if(!mettoTraversa[i]){
                    mettoTraversa[i] = true;
                    o.setIndex(i);
                    mutex.release();
                    return true;
                }
            }
            mutex.release();
            return false;
        }
        if(tipo == 1){
            for (int i = 0; i < mettoRotaia.length; i++) {
                if(!mettoRotaia[i]){
                    mettoRotaia[i] = true;
                    o.setIndex(i);
                    mutex.release();
                    return true;
                }
            }
            mutex.release();
            return false;
        }
        mutex.release();
        return false;
    }

    @Override
    protected void termina(int t) throws InterruptedException{
        Operaio o = (Operaio) Thread.currentThread();
        if(t == 0){
            System.out.println("L'operaio ha finito di mettere la traversa sul blocco "+o.getIndex()+" permette ad un operaio di mettere la rotaia");
            mutex.acquire();
            mettoTraversa[o.getIndex()] = false;
            mutex.release();
            piazzoRotaia[o.getIndex()].release();
        }
        else if(t == 1){
            System.out.println("L'operaio ha finito di mettere la rotaia sul blocco "+o.getIndex()+" permette ad un operaio di mettere la rotaia");
            mutex.acquire();
            mettoRotaia[o.getIndex()] = false;
            mutex.release();
            piazzoTraversa[o.getIndex()].release();
        }
    }

    public static void main(String[] args) {
        Ferrovia f = new CantiereFerroviarioSem();
        f.test(4,4);
    }
}
