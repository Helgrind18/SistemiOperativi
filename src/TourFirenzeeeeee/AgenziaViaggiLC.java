package TourFirenzeeeeee;

import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AgenziaViaggiLC extends AgenziaViaggi{
    private Lock l = new ReentrantLock();
    private Condition devoAttendere = l.newCondition();

    private Condition possoEntrare = l.newCondition();
    private LinkedList<Thread> codaFifo = new LinkedList<>();
    private int numTuristiAttuali = 0;
    private boolean terminazione = false;
    private Condition possoUscire = l.newCondition();
    @Override
    protected void attendiFormazioneGruppo() throws InterruptedException {
        l.lock();
        try {
            while(devoAttendere()){
                devoAttendere.await();
            }
            System.out.println("Il gruppo si è formato");

        }finally {
            l.unlock();
        }
    }

    private boolean devoAttendere() {
        return numTuristiAttuali < maxTuristi;
    }

    @Override
    protected void visitaInizia() throws InterruptedException {
        l.lock();
        try {
            System.out.println("Parte uno");
            TimeUnit.SECONDS.sleep(1);
            System.out.println("Ora pausa");
            TimeUnit.SECONDS.sleep(1);
            System.out.println("Parte due");
            TimeUnit.SECONDS.sleep(1);
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void visitaFine() throws InterruptedException {
        l.lock();
        try {
            System.out.println("La visita è terminata, sblocco i turisti ");
            terminazione = true;
            possoUscire.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void turistaInizia() throws InterruptedException {
        l.lock();
        try {
            codaFifo.addLast(Thread.currentThread());
            while(!possoEntrare()){
                possoEntrare.await();
            }
            codaFifo.removeFirst();
            numTuristiAttuali++;
            System.out.println("Entra un turista --> "+numTuristiAttuali);
            if(numTuristiAttuali == maxTuristi){
                System.out.println("Sveglio la guida");
                devoAttendere.signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoEntrare() {
        return codaFifo.getFirst().equals(Thread.currentThread()) && numTuristiAttuali < maxTuristi;
    }

    @Override
    protected void turistaFine() throws InterruptedException {
        l.lock();
        try {
            while(!terminazione){
                possoUscire.await();
            }
            numTuristiAttuali--;
            System.out.println("Un turista esce --> "+numTuristiAttuali);
            if(numTuristiAttuali == 0){
                terminazione = false;
                System.out.println("Sono usciti tutti quanti, adesso sblocco i turisti per entrare");
                possoEntrare.signalAll();
            }
            else {
                possoUscire.signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        AgenziaViaggi a = new AgenziaViaggiLC();
        a.test(100);
    }
}
