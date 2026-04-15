package Cementificio;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CementificioLC extends Cementificio{
    private Lock l = new ReentrantLock();
    private Condition possoEntrare = l.newCondition();
    private List<Thread> attesaFifo = new LinkedList<>();
    private Condition possoPrelevare = l.newCondition();
    private Condition possoRifornire = l.newCondition();
    private int personeAttuali = 0;
    private int sacchiAttuali = P;
    private int prossimoCliente = 0;
    private ArrayList<Thread> ordine = new ArrayList<>();
    @Override
    protected void entra() throws InterruptedException {
        l.lock();
        try {
            attesaFifo.addLast(Thread.currentThread());
            while (!possoEntrare()){
                possoEntrare.await();
            }
            ordine.addLast(attesaFifo.removeFirst());
            possoPrelevare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoEntrare() {
        return personeAttuali < N && attesaFifo.getFirst().equals(Thread.currentThread());
    }

    @Override
    protected void esci() {
        ordine.remove(Thread.currentThread());
        possoEntrare.signalAll();
    }

    @Override
    protected void preleva() throws InterruptedException {
        l.lock();
        try {
            while(!possoPrelevare(Thread.currentThread())){
                possoPrelevare.await();
            }
            sacchiAttuali--;
            System.out.println("Una persona preleva un sacco");
            if(sacchiAttuali == 0){
                System.out.println("Occorre riempire");
                possoRifornire.signal();
                return;
            }
            prossimoCliente = (prossimoCliente+1) % N;
            possoPrelevare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoPrelevare(Thread thread) {
        return ordine.indexOf(thread) == prossimoCliente && sacchiAttuali > 0;
    }

    @Override
    protected void iniziaRifornimento() throws InterruptedException {
        l.lock();
        try {
            while(!possoRifornire()){
                possoRifornire.await();
            }
            System.out.println("Inizio a rifornire");
        }finally {
            l.unlock();
        }
    }

    private boolean possoRifornire() {
        return sacchiAttuali == 0;
    }

    @Override
    protected void terminaRifornimento() throws InterruptedException {
        l.lock();
        try {
            sacchiAttuali = P;
            possoPrelevare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Cementificio c = new CementificioLC();
        c.test(20);
    }
}
