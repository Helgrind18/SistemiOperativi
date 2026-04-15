package SaltoConLastaaa;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class SaltoSem extends Salto {
    private Semaphore mutex = new Semaphore(1);
    private Semaphore effettuoSalto = new Semaphore(0, true);
    private Semaphore esisteSuccessivo = new Semaphore(1);
    private int prossimoNumero = 0;
    private Random random = new Random();
    private final float minAltezza = 4.5f;
    private final float maxAltezza = 6.5f;

    @Override
    protected void inizio(Saltatore s) throws InterruptedException {
        effettuoSalto.acquire();
        System.out.println("Tocca al saltatore " + s.getNumMaglia());
    }

    @Override
    protected int arrivo(Saltatore s) throws InterruptedException {
        s.setAltezza(random.nextFloat(maxAltezza - minAltezza) + minAltezza);
        System.out.println("Il saltatore " + s.getNumMaglia() + " ha effettuato un salto di " + s.getAltezza() + "m");
        mutex.acquire();
        classifica.put(s, s.getAltezza());
        prossimoNumero++;
        mutex.release();
        esisteSuccessivo.release();
        return posizioneClassifica(s);
    }

    private int posizioneClassifica(Saltatore s) throws InterruptedException {
        mutex.acquire();
        int pos = 0;
        for (Saltatore saltatore : classifica.keySet()) {
            if (saltatore.getNumMaglia() == s.getNumMaglia()) {
                break;
            }
            pos++;
        }
        mutex.release();
        return pos;
    }

    @Override
    protected boolean successivo() throws InterruptedException {
        esisteSuccessivo.acquire();
        mutex.acquire();
        if (prossimoNumero == 50) {
            mutex.release();
            System.out.println("Tutti si sono tuffati");
            stampaClassifica();
            return false;
        }
        mutex.release();
        effettuoSalto.release();
        return true;
    }

    private void stampaClassifica() {
        int index = 0;
        for(Saltatore s: classifica.keySet()){
            System.out.println("S:"+s.getNumMaglia()+" --> "+s.getAltezza());
            index++;
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Salto s = new SaltoSem();
        s.test(50);
    }
}
