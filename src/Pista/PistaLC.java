package Pista;

import Pizzeriaa.Cliente;

import java.util.LinkedList;
import java.util.Random;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PistaLC extends Pista {
    private Lock l = new ReentrantLock();
    private Condition possoNoleggiare = l.newCondition();
    private Condition possoEntrare = l.newCondition();
    private Condition possoUscire = l.newCondition();
    private Condition possoRiconsegnare = l.newCondition();
    private LinkedList<Thread> codaFuoriAutodromo = new LinkedList<>();
    private LinkedList<Thread> codaFuoriPista = new LinkedList<>();
    private Random random = new Random();
    private final int minGiri = 3;
    private final int maxGiri = 10;

    @Override
    public void noleggia() throws InterruptedException {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            codaFuoriAutodromo.addLast(Thread.currentThread());
            while (kartisti[p.getEta()] == 0 || !codaFuoriAutodromo.getFirst().equals(Thread.currentThread())) {
                possoNoleggiare.await();
            }
            codaFuoriPista.addLast(codaFuoriAutodromo.removeFirst());
            kartisti[p.getEta()]--;
            possoEntrare.signalAll();

        } finally {
            l.unlock();
        }
    }

    @Override
    public int entraInPista() throws InterruptedException {
        l.lock();
        try {
            while (kartAttuali == maxKart || !codaFuoriPista.getFirst().equals(Thread.currentThread())) {
                possoEntrare.await();
            }
            codaFuoriPista.removeFirst();
            kartAttuali++;
            possoUscire.signalAll();
            return random.nextInt((maxGiri - minGiri) + 1) + minGiri;
        } finally {
            l.unlock();
        }
    }

    @Override
    public void lasciaPista() throws InterruptedException {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            while (p.getGiri() != 0) {
                possoUscire.await();
            }
            kartAttuali--;
            p.setHaFinito(true);
            possoEntrare.signalAll();
            possoRiconsegnare.signalAll();
        } finally {
            l.unlock();
        }
    }

    @Override
    public void riconsegna() throws InterruptedException {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            while (!p.isHaFinito()){
                possoRiconsegnare.await();
            }
            kartisti[p.getEta()]++;
            possoNoleggiare.signalAll();
        } finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Pista p = new PistaLC();
        p.test(5,15);
    }
}
