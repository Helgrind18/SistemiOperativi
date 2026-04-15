package Funiviaaaa;

import java.util.LinkedList;
import java.util.concurrent.Semaphore;

public class FuniviaSem extends Funivia{
    private Semaphore mutex = new Semaphore(1); // accesso alla sezione critica
    private Semaphore [] possoSalire = new Semaphore[tipi];
    private Semaphore [] possoScendere = new Semaphore[tipi];
    private Semaphore iniziaSalita = new Semaphore(1);
    private Semaphore permettiDiscesa = new Semaphore(0);
    private LinkedList<Long> IdTuristi = new LinkedList<>();
    private int turno = 0;

    public FuniviaSem() {
        for (int i = 0; i < tipi; i++) {
            possoSalire[i] = new Semaphore(0);
            possoScendere[i] = new Semaphore(0);
        }
    }

    @Override
    protected void pilotaStart() throws InterruptedException {
        iniziaSalita.acquire();
        System.out.println("Il pilota è a valle, attende che salgano tutti i turisti di tipo "+turno);
        possoSalire[turno].release(maxPersone[turno]);

    }

    @Override
    protected void pilotaEnd() throws InterruptedException {
        permettiDiscesa.acquire();
        System.out.println("Sono arrivato in cima con queste persone "+IdTuristi);
        possoScendere[turno].release(maxPersone[turno]);
    }

    @Override
    protected void turistaSali(int t) throws InterruptedException {
        possoSalire[t].acquire();
        mutex.acquire();
        System.out.println("Entra una persona di tipo "+t);
        personeAttuali[t]++;
        IdTuristi.addLast(Thread.currentThread().threadId());
        mutex.release();
        if (personeAttuali[t] == maxPersone[t]){
            System.out.println("Ci sono tutte le persone di tipo "+t+" iniziamo la scalata");
            permettiDiscesa.release();
        }
    }

    @Override
    protected void turistaScendi(int t) throws InterruptedException {
        possoScendere[t].acquire();
        System.out.println("Esce una persona di tipo "+t);
        mutex.acquire();
        personeAttuali[t]--;
        mutex.release();
        if(personeAttuali[t] == 0){
            System.out.println("Sono usciti tutti, ora permetto al pilota di prelevare altre persone");
            mutex.acquire();
            turno = 1 - turno;
            IdTuristi.clear();
            mutex.release();
            iniziaSalita.release();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Funivia f = new FuniviaSem()    ;
        f.test(18,9);
    }
}
