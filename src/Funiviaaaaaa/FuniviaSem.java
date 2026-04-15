package Funiviaaaaaa;

import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Semaphore;

public class FuniviaSem extends Funvia {
    private Semaphore[] possoSalire = new Semaphore[2];
    private int [] max = {6,3};
    private Semaphore[] possoScendere = new Semaphore[2];
    private Semaphore pilotaStart = new Semaphore(1);
    private List<Long> cabina = new LinkedList<>();
    private Semaphore mutex = new Semaphore(1);
    private int turno = 0;
    private int [] attuali = new int[2];

    public FuniviaSem() {
        for (int i = 0; i < possoSalire.length; i++) {
            possoSalire[i] = new Semaphore(0);
            possoScendere[i] = new Semaphore(0);
        }
    }

    @Override
    protected void pilotaStart() throws InterruptedException {
        pilotaStart.acquire();
        System.out.println("Il pilota è a valle, attende che salgano i turisti di tipo "+turno);
        possoSalire[turno].release(max[turno]);
        pilotaStart.acquire();
        System.out.println("Il pilota può partire");
    }

    @Override
    protected void pilotaEnd() throws InterruptedException {
        System.out.println("Il pilota è in cima con "+cabina);
        System.out.println("Permette a loro di uscire");
        possoScendere[turno].release(max[turno]);
    }

    @Override
    protected void turistaSali(int t) throws InterruptedException {
        possoSalire[t].acquire();
        mutex.acquire();
        attuali[t]++;
        System.out.println("Entra una persona di tipo "+t+" --> "+attuali[t]);
        cabina.addLast(Thread.currentThread().threadId());
        if(attuali[t] == max[t]){
            System.out.println("Ci sono tutti, permetto al turista di partire");
            pilotaStart.release();
        }
        mutex.release();
    }

    @Override
    protected void turistaScendi(int t) throws InterruptedException {
        possoScendere[t].acquire();
        System.out.println("Esce una persona di tipo "+t);
        mutex.acquire();
        attuali[t] --;
        if(attuali[t] == 0){
            turno = 1-turno;
            cabina.clear();
            System.out.println("Sono usciti tutti i turisti di tipo "+t+" permetto al pilota di farne salire altri");
            pilotaStart.release();
        }
        mutex.release();
    }

    public static void main(String[] args) {
        Funvia f = new FuniviaSem() ;
        f.test(18,9);
    }
}
