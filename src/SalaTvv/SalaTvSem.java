package SalaTvv;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class SalaTvSem extends SalaTv{
    private Semaphore entraSala = new Semaphore(maxPersone,true);
    private Semaphore mutex = new Semaphore(1);
    private int canaleTrasmesso = 0;
    private int [] personeCheGuardanoCanale = new int[numCanali+1];
    private Semaphore [] attesaCanale = new Semaphore[numCanali+1];
    private Random random = new Random();

    public SalaTvSem() {
        for (int i = 0; i < attesaCanale.length; i++) {
            attesaCanale[i] = new Semaphore(0);
        }
    }

    @Override
    protected int scegli() throws InterruptedException{
        int scelta = 0;
        mutex.acquire();
        scelta = random.nextInt(numCanali)+1;
        mutex.release();
        //System.out.println("Una persona sceglie il canale -> "+scelta);
        return scelta;
    }

    @Override
    protected void entra() throws InterruptedException {
        entraSala.acquire();
        mutex.acquire();
        personeAttuali++;
        Persona p = (Persona) Thread.currentThread();
        personeCheGuardanoCanale[p.getCanale()]++;
        if(personeAttuali == 1 || canaleTrasmesso == p.getCanale()){
            System.out.println("Persone attuali: "+personeAttuali+" che guardano il canale "+p.getCanale()+" --> "+personeCheGuardanoCanale[p.getCanale()]);
            canaleTrasmesso = p.getCanale();
            mutex.release();
            return;
        }
        mutex.release();
        //se sono qua significa che ci sia più di una persona e che il canale che sia attivo non sia quello della persona
        System.out.println("Io volevo guardare il canale "+p.getCanale()+" ma ci sono ancora "+personeCheGuardanoCanale[canaleTrasmesso]+" persone che guardando il canale "+canaleTrasmesso);
        attesaCanale[p.getCanale()].acquire();

    }

    @Override
    protected void esce() throws InterruptedException {
        mutex.acquire();
        personeCheGuardanoCanale[canaleTrasmesso]--;
        System.out.println("Una persona ha finito di guardare il canale "+canaleTrasmesso+" --> "+personeCheGuardanoCanale[canaleTrasmesso]);
        personeAttuali--;
        if(personeCheGuardanoCanale[canaleTrasmesso] == 0){
            System.out.println("Nessuno sta più guardando il canale "+canaleTrasmesso+" vado alla ricerca del canale con più attese --> "+ Arrays.toString(personeCheGuardanoCanale));
            entraSala.release();
            mutex.release();
            sbloccaCanale();
            return;
        }
        mutex.release();
        entraSala.release();
    }

    private void sbloccaCanale() throws InterruptedException{
        mutex.acquire();
        int index = -1;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < personeCheGuardanoCanale.length; i++) {
            if(personeCheGuardanoCanale[i] > max){
                max = personeCheGuardanoCanale[i];
                index = i;
            }
        }
        canaleTrasmesso = index;
        System.out.println("Il prossimo canale ad essere trasmesso sarà "+canaleTrasmesso);
        mutex.release();
        attesaCanale[canaleTrasmesso].release(max);
    }

    public static void main(String[] args) {
        SalaTv s = new SalaTvSem();
        s.test(100);
    }
}
