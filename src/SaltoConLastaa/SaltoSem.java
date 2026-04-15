package SaltoConLastaa;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class SaltoSem extends Salto{
    private Semaphore possoChiamare = new Semaphore(1);
    private Semaphore [] inizio = new Semaphore[NSALTATORI];
    private int prossimoSaltatore = -1;

    public SaltoSem() {
        for (int i = 0; i < inizio.length; i++) {
            inizio[i] = new Semaphore(0);
        }
    }
    private final float minAltezza = 4.5f;
    private final float maxAltezza = 6.5f;
    private Random random = new Random();
    @Override
    protected void inizio(Saltatore s) throws InterruptedException {
        inizio[s.getNumMaglia()].acquire();
        float a = random.nextFloat(maxAltezza-minAltezza)+minAltezza;
        s.setAltezza(a);
    }

    @Override
    protected int arrivo(Saltatore s) throws InterruptedException {
        System.out.println("Altezza raggiunta da "+s.getNumMaglia()+" = "+s.getAltezza());
        classifica.put(s,s.getAltezza());
        int posizioneTemporanea = getPosizione(s);
        possoChiamare.release();
        return posizioneTemporanea;
    }

    private int getPosizione(Saltatore s) {
        int index = 0;
        for(Saltatore curr: classifica.keySet()){
            if(curr.getNumMaglia() == s.getNumMaglia()){
                return index;
            }
            index++;
        }
        return index;
    }

    @Override
    protected boolean successivo() throws InterruptedException {
        if(prossimoSaltatore == NSALTATORI-1){
            return false;
        }
        possoChiamare.acquire();
        prossimoSaltatore = (prossimoSaltatore + 1)%NSALTATORI;
        inizio[prossimoSaltatore].release();
        return true;
    }

    public static void main(String[] args) throws InterruptedException{
        Salto s = new SaltoSem();
        s.test(50);
    }
}
