package Funiviaaaaa;

import CallCenterrrrr.Cliente;
import Laghetto.Addetto;

import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FuniviaLC extends Funivia{
    private Lock l = new ReentrantLock();
    private Condition possoIniziare = l.newCondition();
    private Condition possoTerminare = l.newCondition();
    private Condition [] possoSalire = new Condition[tipi];
    private Condition [] possoScendere = new Condition[tipi];
    private LinkedList<Long> IDTuristi = new LinkedList<>();
    private boolean terminazione = false;
    private boolean valle = false;
    private boolean discesa = false;
    private final int [] maxPersone = {6,3};
    private final int [] personeAttuali = {0,0};

    public FuniviaLC() {
        for (int i = 0; i < possoSalire.length; i++) {
            possoSalire[i] = l.newCondition();
            possoScendere[i] = l.newCondition();
        }
    }

    @Override
    protected void pilotaStart() throws InterruptedException {
        l.lock();
        try {
            while(!possoPartire()){
                possoIniziare.await();
            }
            valle = true;
            System.out.println("Abilito i turisti del turno "+turno);
            possoSalire[turno].signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoPartire() {
        return IDTuristi.isEmpty();
    }

    @Override
    protected void pilotaEnd() throws InterruptedException {
        l.lock();
        try {
            while(!terminazione){
                possoTerminare.await();
            }
            System.out.println("Ho terminato il viaggio con questi turisti --> "+IDTuristi);
            System.out.println("Adesso permetto loro l'uscita");
            terminazione = false;
            discesa = true;
            possoScendere[turno].signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void turistaSali(int t) throws InterruptedException {
        l.lock();
        try {
            while(!possoSalire(t)){
                possoSalire[t].await();
            }
            System.out.println("Sale una persona di tipo "+t);
            personeAttuali[t]++;
            IDTuristi.addLast(Thread.currentThread().threadId());
            if(personeAttuali[t] == maxPersone[t]){
                System.out.println("Inizia la salita con "+IDTuristi);
                terminazione = true;
                valle = false;
                possoTerminare.signal();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoSalire(int t) {
        return turno == t && valle && personeAttuali[t] < maxPersone[t];
    }

    @Override
    protected void turistaScendi(int t) throws InterruptedException {
        l.lock();
        try {
            while(!discesa){
                possoScendere[t].await();
            }
            personeAttuali[t]--;
            System.out.println("Esce una persona di tipo "+t+" rimanenti = "+personeAttuali[t]);
            if(personeAttuali[t] == 0){
                IDTuristi.clear();
                turno = (turno+1)%tipi;
                discesa = false;
                System.out.println("Sono scesi tutti ");
                possoIniziare.signal();
            }
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Funivia f = new FuniviaLC();
        f.test();
    }
}
