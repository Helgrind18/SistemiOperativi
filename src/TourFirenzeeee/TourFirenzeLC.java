package TourFirenzeeee;

import UfficioPostaleeeee.Cliente;

import java.sql.Time;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TourFirenzeLC extends TourFirenze{
    private Lock l = new ReentrantLock();
    private Condition attendo = l.newCondition();
    private List<Thread> attesaFifo = new LinkedList<>();
    private int personeAttuali = 0;
    private Condition possoEntrare = l.newCondition();
    private Condition inizia = l.newCondition();
    private Condition possoUscire = l.newCondition();
    private boolean fine, inGiro, inizio;
    @Override
    protected void attendiFormazioneGruppo() throws InterruptedException {
        l.lock();
        try {
            while (!possoPartire()){
                attendo.await();
            }
            inizio = true;
        }finally {
            l.unlock();
        }
    }

    private boolean possoPartire() {
        return personeAttuali >= maxPersone;
    }

    @Override
    protected void visitaInizia() throws InterruptedException{
        l.lock();
        try {
            inizio = false;
            inGiro = true;
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void visitaFine() {
        l.lock();
        try {
            fine = true;
            possoUscire.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void turistaInizia() throws InterruptedException {
        l.lock();
        try {
            attesaFifo.addLast(Thread.currentThread());
            while(!possoIniziare()){
                possoEntrare.await();
            }
            attesaFifo.removeFirst();
            personeAttuali++;
            TimeUnit.MILLISECONDS.sleep(400);
            System.out.println("Persone in tour = "+personeAttuali);
            attendo.signalAll();
            possoEntrare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoIniziare() {
        return attesaFifo.getFirst().equals(Thread.currentThread()) && !inGiro;
    }

    @Override
    protected void turistaFine() throws InterruptedException{
        l.lock();
        try {
            while(!fine){
                possoUscire.await();
            }
            personeAttuali--;
            if(personeAttuali == 0){
                System.out.println("Sono usciti tutti");
                fine = false;
                inGiro = false;
                possoEntrare.signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        TourFirenze t = new TourFirenzeLC();
        t.test(60);
    }
}
