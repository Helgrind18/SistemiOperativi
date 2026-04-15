package FerryBoatt;

import java.util.LinkedList;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ferryBoatLC extends FerryBoat{
    private Lock l = new ReentrantLock();
    private Condition possoImbarcare = l.newCondition();
    private boolean imbarco = true;
    private boolean termina, scendi;
    private Condition possoSalire = l.newCondition();
    private Condition possoTerminare = l.newCondition();
    private Condition possoScendere = l.newCondition();
    private LinkedList<Thread> codaFifo = new LinkedList<>();
    private Stack<Thread> inBarca = new Stack<>()   ;

    @Override
    protected void sali() throws InterruptedException {
        l.lock();
        try {
            codaFifo.addLast(Thread.currentThread());
            while(!possoSalire()){
                possoSalire.await();
            }
            autoAttuali ++;
            System.out.println("Si imbarca "+codaFifo.getFirst().getName()+" --> "+autoAttuali);
            inBarca.push(codaFifo.removeFirst());
            System.out.println("Tempo del parcheggio");
           // TimeUnit.SECONDS.sleep(1);
            if(inBarca.size() == maxAuto){
                System.out.println("Ci sono tutti, allora permetto all'addetto di partire "+inBarca);
                System.out.println("Inizia la traghettata");
                termina = true;
                imbarco = false;
                possoTerminare.signal();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoSalire() {
        return codaFifo.getFirst().equals(Thread.currentThread()) && autoAttuali < maxAuto && imbarco;
    }

    @Override
    protected void parcheggiatiEScendi() throws InterruptedException {
        l.lock();
        try {
            while (!possoScendere()){
                possoScendere.await();
            }
            System.out.println("Esce "+inBarca.pop().getName());
            autoAttuali--;
            if(autoAttuali == 0){
                scendi = false;
                imbarco = true;
                possoImbarcare.signal();
            }
            possoScendere.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoScendere() {
        return scendi && inBarca.peek().equals(Thread.currentThread());
    }

    @Override
    protected void imbarca() throws InterruptedException {
        l.lock();
        try {
            while(!possoImbarcare()){
                possoImbarcare.await();
            }
            possoSalire.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoImbarcare() {
        return imbarco && autoAttuali < maxAuto;
    }

    @Override
    protected void terminaTraghettata() throws InterruptedException {
        l.lock();
        try {
            while(!termina){
                possoTerminare.await();
            }
            termina = false;
            System.out.println("Permetto alla prima auto di uscire");
            scendi = true;
            possoScendere.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        FerryBoat fb = new ferryBoatLC();
        fb.test(150);
    }
}
