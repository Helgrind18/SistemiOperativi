package SaltoConLastaaaa;

import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SaltoSem extends Gara{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore [] ordine = new Semaphore[N];
    private Semaphore chiamoProssimo = new Semaphore(1);
    private int prossimoSalto = -1;
    private Random random = new Random();
    private final float minAltezza = 4.5f;

    public SaltoSem() {
        for (int i = 0; i < N; i++) {
            ordine[i] = new Semaphore(0);
        }
    }

    @Override
    protected void inizio(Saltatore s) throws InterruptedException {
        ordine[s.getNumero()].acquire();
        System.out.println("Tocca al saltatore "+s.getNumero());
    }

    @Override
    protected int arrivo(Saltatore s) throws InterruptedException {
        s.setAltezza(random.nextFloat(2)+minAltezza);
        System.out.println("Il quale salta per "+s.getAltezza());
        classifica.put(s,s.getAltezza());
        TimeUnit.MILLISECONDS.sleep(2);
        chiamoProssimo.release();
        return getPosizione(s);
    }

    private int getPosizione(Saltatore s) {
        int i = 0;
        for(Saltatore saltatore: classifica.keySet()){
            if(saltatore.getNumero() == s.getNumero()){
                return i;
            }
            i++;
        }
        return i;
    }

    @Override
    protected boolean successivo() throws InterruptedException {
        chiamoProssimo.acquire();
        if(prossimoSalto == N-1){
            return false;
        }
        prossimoSalto++;
        System.out.println("Prossimo saltatore sarà "+prossimoSalto);
        ordine[prossimoSalto].release();
        return true;
    }

    public static void main(String[] args) throws InterruptedException{
        Gara g = new SaltoSem();
        g.test(50);
    }
}
