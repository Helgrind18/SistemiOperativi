package TourFirenzeeeee;

import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TourFirenzeLock extends AgenziaTuristi {
    private final int numMaxCoda = 5;
    private Lock l = new ReentrantLock();

    private Condition attendiFormazione = l.newCondition(); // serve alla guida per attendere che si formi il gruppo
    private Condition attendiEntrata = l.newCondition(); //serve al turista per bloccarsi finchè non può entrare
    private Condition attendiUscita = l.newCondition(); // serve al tursita per bloccarsi finchè non può scendere
    private Condition attendiInizioTour = l.newCondition(); //serve al turista al finedi iniziare il tour
    private Condition attendiFineTour = l.newCondition(); // è triviale
    private boolean inizioGiro = false;
    private boolean fineGiro = false;
    private int numPersoneAttuali = 0;
    private LinkedList<Thread> codaFIFO = new LinkedList<>();
    private LinkedList<Thread> personeInTour = new LinkedList<>();


    @Override
    public void attendiFormazioneGruppo() throws InterruptedException {
        l.lock();
        try {
            while(numPersoneAttuali != numMaxCoda){
                attendiFormazione.await();
            }
            System.out.println("attendiFormazione");
            inizioGiro = true;
            fineGiro = false;
            attendiInizioTour.signal();
        }finally {
            l.unlock();
        }
    }



    @Override
    public void visitaInizia() throws InterruptedException {
        l.lock();
        try {
            while(!inizioGiro){
                attendiInizioTour.await();
            }
            System.out.println("visitaInizia");
            System.out.println("Inizio il tour con questa coda "+personeInTour);
            fineGiro = true;
            inizioGiro = false;
            attendiFineTour.signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void turistaInizia() throws InterruptedException {
        l.lock();
        try {
            codaFIFO.addLast(Thread.currentThread());
            while(numPersoneAttuali == 5 || !codaFIFO.getFirst().equals(Thread.currentThread())){
                System.out.println("NumeroPersone = "+numPersoneAttuali+" coda = "+codaFIFO+"\n thread = "+Thread.currentThread());
                attendiEntrata.await();
            }
            numPersoneAttuali++;
            System.out.println("turistaInizia "+numPersoneAttuali);
            personeInTour.add(Thread.currentThread());
            codaFIFO.removeFirst();
            System.out.println("Persone in tour = "+personeInTour);

            attendiFormazione.signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void visitaFine() throws InterruptedException {
        l.lock();
        try {
            while (!fineGiro){
                attendiFineTour.await();
            }
            System.out.println("visitaFine");
            System.out.println("Finisco il tour con questa coda "+personeInTour);
            //numPersoneAttuali = 0;
            personeInTour.clear();
            attendiUscita.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void turistaFine() throws InterruptedException {
        l.lock();
        try {
            while(!fineGiro){
                attendiUscita.await();
            }
            numPersoneAttuali--;
            System.out.println("turistaFine "+numPersoneAttuali);
            attendiEntrata.signalAll();
            fineGiro = false;
            
        }finally {
            l.unlock();
        }
    }
    public static void main(String[] args) {
        AgenziaTuristi tfl = new TourFirenzeLock();
        tfl.test(20);
    }
}
