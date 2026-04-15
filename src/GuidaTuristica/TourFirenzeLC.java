package GuidaTuristica;

import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TourFirenzeLC extends TourFirenze{
    private Lock l = new ReentrantLock();
    private Condition devoAttendereFormazioneGruppo = l.newCondition();
    private Condition possoIniziareGuida = l.newCondition();
    private Condition possoFinireGuida = l.newCondition();
    private Condition possoIniziareTurista = l.newCondition();
    private Condition possoFinireTurista = l.newCondition();
    private LinkedList<Thread> codaFifo = new LinkedList<>();
    private boolean possoIniziareGiro, possoTerminareGiro, permessoUscita;

    @Override
    public void attendiFormazioneGruppo() throws InterruptedException {
        l.lock();
        try {
            while(maxPersone != personeAttuali){
                devoAttendereFormazioneGruppo.await();
            }
            //se sono qua significa che ci siano tutti, allora la guida può partire
            possoIniziareGuida.signal();
            possoIniziareGiro = true;
        }finally {
            l.unlock();
        }
    }

    @Override
    public void visitaInizia() throws InterruptedException {
        l.lock();
        try {
            while(!possoIniziareGiro){
                possoIniziareGuida.await();
            }
            possoIniziareGiro = false;
            possoTerminareGiro = true;
            possoFinireGuida.signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void visitaFine() throws InterruptedException {
        l.lock();
        try {
            while(!possoTerminareGiro){
                possoFinireGuida.await();
            }
            possoTerminareGiro = false;
            permessoUscita = true;
            possoFinireTurista.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void turistaInizia() throws InterruptedException {
        l.lock();
        try {
            codaFifo.addLast(Thread.currentThread());
            System.out.println(codaFifo +" "+Thread.currentThread().getName());
            while(personeAttuali == maxPersone || !codaFifo.getFirst().equals(Thread.currentThread())){
                possoIniziareTurista.await();
            }
            //se sono qua significa che il turista sia effettivamente entrato nel gruppo
            personeAttuali ++;
            System.out.println(codaFifo.getFirst().getName()+" "+personeAttuali);
            codaFifo.removeFirst();
            if(personeAttuali == maxPersone){
                System.out.println("Allora sblocco la guida");
                devoAttendereFormazioneGruppo.signal();
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    public void turistaFine() throws InterruptedException {
        l.lock();
        try {
            while(!permessoUscita){
                possoFinireTurista.await();
            }
            //se sono qua significa che tutti i turisti debbano uscire
            personeAttuali--;
            System.out.println("Il turista "+Thread.currentThread().getName()+" se ne va "+personeAttuali);
            if(personeAttuali == 0){
                System.out.println("Allora permetto alle persone di entrare");
                possoIniziareTurista.signalAll();
                permessoUscita = false;
                return;
            }
            possoFinireTurista.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        TourFirenze tf = new TourFirenzeLC();
        tf.test();
    }
}
