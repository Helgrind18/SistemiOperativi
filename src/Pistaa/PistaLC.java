package Pistaa;

import java.nio.file.NotLinkException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Random;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PistaLC extends Pista{
    private Lock l = new ReentrantLock();
    private Condition possoNoleggiare = l.newCondition();
    private LinkedList<Thread> codaNoleggi = new LinkedList<>();
    private LinkedList<Thread> fuoriPista = new LinkedList<>();
    private Condition possoEntrare = l.newCondition();
    private Condition possoUscire = l.newCondition();
    //private Condition possoRiconsegnare = l.newCondition();
    private int pilotiAttualiInPista = 0;
    @Override
    public void noleggia() throws InterruptedException {
        l.lock();
        try {
            codaNoleggi.addLast(Thread.currentThread());
            while(!possoNoleggiare()){
                possoNoleggiare.await();
            }
            Pilota p = (Pilota) Thread.currentThread();
            System.out.println("Posso noleggiare un kart di tipo "+p.getEta()+" perchè "+ Arrays.toString(goKart));
            goKart[p.getEta()]--;
            fuoriPista.addLast(Thread.currentThread());
            System.out.println("Coda fuori pista "+fuoriPista);
            codaNoleggi.removeFirst();
            possoEntrare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoNoleggiare() {
        Pilota p = (Pilota) Thread.currentThread();
        return goKart[p.getEta()] > 0 && codaNoleggi.getFirst().equals(Thread.currentThread());
    }

    private Random random = new Random();
    @Override

    public int entraInPista() throws InterruptedException {
        l.lock();
        try {
            while(!possoEntrareInPista()){
                possoEntrare.await();
            }
            Pilota p = (Pilota) Thread.currentThread();
            int giri = random.nextInt((10-3)+1)+3;
            System.out.println("Entra in pista "+p.getName());
            fuoriPista.removeFirst();
            pilotiAttualiInPista++;
            possoUscire.signalAll();
            return giri;
        }finally {
            l.unlock();
        }
    }

    private boolean possoEntrareInPista() {
       return pilotiMax > pilotiAttualiInPista && fuoriPista.getFirst().equals(Thread.currentThread());
    }

    @Override
    public void lasciaPista() throws InterruptedException {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            while(!possoLasciarePista(p)){
                possoUscire.await();
            }
            System.out.println("Esce "+p.getName());
            pilotiAttualiInPista--;
            possoEntrare.signalAll();

        }finally {
            l.unlock();
        }
    }

    private boolean possoLasciarePista(Pilota p) {
        return p.isPossoLasciarePista();
    }

    @Override
    public void riconsegna() throws InterruptedException {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            goKart[p.getEta()]++;
            System.out.println("Sblocco i noleggi ");
            possoNoleggiare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Pista p = new PistaLC();
        p.test(5,15);
    }
}
