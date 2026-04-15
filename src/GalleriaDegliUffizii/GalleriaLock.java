package GalleriaDegliUffizii;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class GalleriaLock extends Galleria{
    private Lock l = new ReentrantLock();
    private Condition [] attendiVisitatori = new Condition[guide];
    private Condition [] possoUscire = new Condition[guide];
    private Condition [] possoEntrare = new Condition[guide];
    private Condition [] possoTerminare = new Condition[guide];
    private Map<Integer, LinkedList<Thread>> code = new TreeMap<>();
    private boolean [] inGiro = new boolean[guide];
    private boolean [] permessoUscita = new boolean[guide];
    private int [] visitatoriAttuali = new int[guide];
    private int maxPersone = 200;
    private int personeAttuali = 0;
    public GalleriaLock() {
        for (int i = 0; i < guide; i++) {
            attendiVisitatori[i] = l.newCondition();
            possoEntrare[i] = l.newCondition();
            possoUscire[i] = l.newCondition();
            possoTerminare[i] = l.newCondition();
            code.put(i,new LinkedList<>());
        }
    }

    private boolean [] termina = new boolean[guide];

    @Override
    protected void iniziaVisita(int lingua) throws InterruptedException {
        l.lock();
        try {
            LinkedList<Thread> curr = code.get(lingua);
            curr.addLast(Thread.currentThread());
            code.put(lingua,curr);
            while(!possoIniziareVisita(lingua)){
                possoEntrare[lingua].await();
            }
            personeAttuali++;
            visitatoriAttuali[lingua]++;
            if(visitatoriAttuali[lingua] == maxVisitatori){
                inGiro[lingua] = true;
                System.out.println("Il gruppo è completo, sveglio la guida");
                termina[lingua] = true;
                possoTerminare[lingua].signal();
            }
            //possoEntrare[lingua].signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoIniziareVisita(int lingua) {
        return code.get(lingua).size() < maxVisitatori && !inGiro[lingua] && Thread.currentThread().equals(code.get(lingua).getFirst());
    }

    @Override
    protected void esci(int lingua) throws InterruptedException {
        l.lock();
        try {
            while(!possoUscire(lingua)){
                possoUscire[lingua].await();
            }
            personeAttuali--;
            visitatoriAttuali[lingua]--;
            System.out.println("Esce una persona dal gruppo "+lingua+" rimanenti: "+visitatoriAttuali[lingua]);
            if(visitatoriAttuali[lingua] == 0){
                System.out.println("Tutte le persone dal gruppo "+lingua+" sono uscite, sveglio la guida");
                LinkedList<Thread> nuova = new LinkedList<>();
                code.put(lingua,nuova);
                inGiro[lingua] = false;
                permessoUscita[lingua] = false;
                attendiVisitatori[lingua].signal();
            }
            possoUscire[lingua].signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoUscire(int lingua) {
        return permessoUscita[lingua];
    }

    @Override
    protected void attendiVisitatori(int lingua) throws InterruptedException {
        l.lock();
        try {
            while(!possoIniziareIlGiro(lingua)){
                attendiVisitatori[lingua].await();
            }
            inGiro[lingua] = false;
            System.out.println("La guida "+lingua+" attende che il suo gruppo si formi");
            termina[lingua] = true;
            possoEntrare[lingua].signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoIniziareIlGiro(int lingua) {
        return !inGiro[lingua] && personeAttuali < maxVisitatori;
    }

    @Override
    protected void terminaVisita(int lingua) throws InterruptedException {
        l.lock();
        try {
            while(!termina[lingua]){
                possoTerminare[lingua].await();
            }
            inGiro[lingua] = true;
            System.out.println("La guida "+lingua+" ha terminato la visita, ha riportato i visitatori all'uscita e ora li fa uscire");
            permessoUscita[lingua] = true;
            possoUscire[lingua].signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args)throws InterruptedException {
        Galleria g = new GalleriaLock();
        g.test(5,300);
    }
}
