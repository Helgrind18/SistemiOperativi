package CasaDiCura;

import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CasaDiCuraLC extends CasaDiCura{
    private Lock l = new ReentrantLock();
    private Condition inizioOperazione = l.newCondition();
    private Condition possoUscireOperazione = l.newCondition();
    private LinkedList<Thread> coda = new LinkedList<>();
    private Condition possoEntrareSalaAttesa = l.newCondition();
    private Condition finiscoOperazione = l.newCondition();
    private boolean possoUscireOspedale = false;
    private boolean hoFinitoOperazione = false;
    private boolean possoOperare = false;
    @Override
    public void chiamaEIniziaOperazione() throws InterruptedException {
        l.lock();
        try {
            while(pazientiAttualiInSala == 0 || !possoOperare){
                inizioOperazione.await();
            }
            System.out.println("coda = "+coda);
            hoFinitoOperazione = true;
            pazientiAttualiInSala--;
            finiscoOperazione.signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void fineOperazione() throws InterruptedException {
        l.lock();
        try {
            while(!hoFinitoOperazione){
                finiscoOperazione.await();
            }
            hoFinitoOperazione = false;
            possoUscireOspedale = true;
            possoUscireOperazione.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void pazienteEntra() throws InterruptedException {
        l.lock();
        try {
            while(pazientiAttualiInSala == 3){
                possoEntrareSalaAttesa.await();
            }
            pazientiAttualiInSala++;
            possoOperare = true;
            coda.addLast(Thread.currentThread()); // risveglio dal medico è FIFO
            System.out.println("È entrato un paziente, "+Thread.currentThread().getName()+" sveglio il medico");
            inizioOperazione.signal();
        }finally {
            l.unlock();
        }
    }


    @Override
    public void pazienteEsci() throws InterruptedException {
        l.lock();
        try {
            while(!possoUscireOspedale || !coda.getFirst().equals(Thread.currentThread())){
                possoUscireOperazione.await();
            }
            System.out.println("Thread current = "+Thread.currentThread().getName());
            System.out.println("Rimuovo dalla coda il primo ");
            coda.removeFirst();
            possoEntrareSalaAttesa.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        CasaDiCura c = new CasaDiCuraLC();
        c.test(6);
    }
}
