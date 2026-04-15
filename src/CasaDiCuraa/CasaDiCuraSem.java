package CasaDiCuraa;

import java.util.LinkedList;
import java.util.concurrent.Semaphore;

public class CasaDiCuraSem extends CasaDiCura{
    private Semaphore salaPreparazione = new Semaphore(3,true);
    private Semaphore possoChiamare = new Semaphore(1);
    private Semaphore possoEntrare = new Semaphore(0,true);
    private Semaphore possoUscire = new Semaphore(0);
    private Semaphore possoOperare = new Semaphore(0);
    private LinkedList<Thread> fifo = new LinkedList<>();
    @Override
    protected void chiamaEiniziaOperazione() throws InterruptedException {
        possoChiamare.acquire();
        System.out.println("Chiamo il prossimo paziente");
        possoEntrare.release();
    }

    @Override
    protected void fineOperazione() throws InterruptedException {
        possoOperare.acquire();
        System.out.println("Operazione finita");
        possoUscire.release();
    }

    @Override
    protected void pazienteEntra() throws InterruptedException {
        salaPreparazione.acquire();
        possoEntrare.acquire();
        System.out.println("Tocca a me "+Thread.currentThread().getName());
        salaPreparazione.release();
        possoOperare.release();
    }

    @Override
    protected void pazienteEsci() throws InterruptedException {
        possoUscire.acquire();
        possoChiamare.release();
    }

    public static void main(String[] args) throws InterruptedException{
        CasaDiCura c = new CasaDiCuraSem();
        c.test();
    }
}
