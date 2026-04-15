package GalleriaDegliUffiziiii;

import CallCenterrrrrr.CallCenter;

import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class GalleriaLC extends Galleria{
    private Lock l = new ReentrantLock();
    private Condition possoEntrare = l.newCondition();
    //private Condition possoIniziareVisita = l.newCondition();
    private Condition attendiVisita = l.newCondition();
    private Condition possoUscire = l.newCondition();
    private LinkedList<Thread> codaEntrata = new LinkedList<>();
    private boolean [] entrata = new boolean[numGuide];
    private boolean [] inizio = new boolean[numGuide];
    private boolean [] termina = new boolean[numGuide];

    public GalleriaLC() {
        for (int i = 0; i < inizio.length; i++) {
            inizio[i] = true;
        }
    }

    @Override
    protected void iniziaVisita(int lingua) throws InterruptedException {
        l.lock();
        try {
            codaEntrata.addLast(Thread.currentThread());
            while(!possoEntrare(lingua)){
                possoEntrare.await();
            }
            visitatoriAttuali[lingua]++;
            visitatori++;
            if(visitatoriAttuali[lingua] == maxVisitatori){
                System.out.println("Ci sono tutti quanti i visitatori per la lingua "+lingua);
                attendiVisita.signalAll();
            }
            codaEntrata.removeFirst();
        }finally {
            l.unlock();
        }
    }

    private boolean possoEntrare(int lingua) {
        return entrata[lingua] && visitatoriAttuali[lingua] < maxVisitatoriPerGuida && visitatori < maxVisitatori;
    }

    @Override
    protected void esci(int lingua) throws InterruptedException {
        l.lock();
        try {
            while(!termina[lingua]){
                possoUscire.await();
            }
            //System.out.println("Esce una persona per la lingua "+lingua);
            visitatori--;
            visitatoriAttuali[lingua]--;
            if(visitatoriAttuali[lingua] == 0){
                System.out.println("Sono usciti tutti i visitatori per la lingua "+lingua);
                termina[lingua] = false;
                inizio[lingua] = true;
                attendiVisita.signalAll();
            }
            else {
                possoUscire.signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void attendiVisitatori(int lingua) throws InterruptedException {
        l.lock();
        try {
            while(devoAttendere(lingua)){
                attendiVisita.await();
            }
            System.out.println("La guida "+lingua+" attende che si formi il gruppo");
            entrata[lingua] = true;
            possoEntrare.signalAll();
            TimeUnit.MILLISECONDS.sleep(100);
            System.out.println("La guida "+lingua+" ha smesso di attendere la formazione del gruppo");
            entrata[lingua] = false;
        }finally {
            l.unlock();
        }
    }

    private boolean devoAttendere(int lingua) {
        return !inizio[lingua];
    }

    @Override
    protected void terminaVisita(int lingua) throws InterruptedException {
        l.lock();
        try {
            System.out.println("La guida "+lingua+" ha terminato il giro, permette ai suoi visitatori di uscire");
            termina[lingua] = true;
            possoUscire.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Galleria g = new GalleriaLC()  ;
        g.test(300,5);
    }
}
