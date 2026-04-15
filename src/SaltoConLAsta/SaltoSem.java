package SaltoConLAsta;

import java.util.NavigableSet;
import java.util.concurrent.Semaphore;

public class SaltoSem extends Salto{
    private Semaphore mutex = new Semaphore(0); // sezione critica
    private Semaphore [] possoSaltare;
    private Semaphore [] modificaClassifica;// permette al giudice di modificare la classifica
    private int index = 0;

    public SaltoSem() {
        possoSaltare = new Semaphore[NSaltatori];
        modificaClassifica = new Semaphore[NSaltatori];
        possoSaltare[0] = new Semaphore(1);
        modificaClassifica[0] = new Semaphore(1);
        for (int i = 1; i < possoSaltare.length; i++) {
            possoSaltare[i] = new Semaphore(0);
            modificaClassifica[i] = new Semaphore(0);
        }
    }

    @Override
    public void inizio(Saltatore s) throws InterruptedException {
        possoSaltare[s.getSaltatore()].acquire();
        System.out.println("Salta il saltatore "+s.getName());
        modificaClassifica[s.getSaltatore()].release();
    }

    @Override
    public int arrivo(Saltatore s) throws InterruptedException {
        modificaClassifica[s.getSaltatore()].acquire();
        System.out.println("Altezza registrata dal saltatore "+s.getSaltatore() +" = "+s.getAltezza());
        for (int i = 0; i < classifica.size(); i++) {
            if(s.getAltezza() < classifica.get(i).getAltezza()){
                classifica.add(i,s);
                mutex.release();
                return i;
            }
        }
        classifica.addLast(s);
        mutex.release();
        return -1;
    }

    @Override
    public boolean successivo() throws InterruptedException {
        mutex.acquire();
        if(saltatoriRimanenti == NSaltatori){
            return false;
        }
        saltatoriRimanenti++;
        index++;
        possoSaltare[index].release();
        return true;
    }

    public static void main(String[] args) throws InterruptedException {
        Salto s = new SaltoSem();
        s.test(50);
    }
}
