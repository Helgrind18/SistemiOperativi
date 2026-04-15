package Pizzeriaaaaaaa;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PizzeriaLC extends Pizzeria{
    private Lock l = new ReentrantLock();
    private List<Thread> codaFuori = new LinkedList<>();
    private Condition possoEntrare = l.newCondition();
    private Condition possoMangiare = l.newCondition();
    private Condition possoPreparare = l.newCondition();
    private int personeDentro = 0;
    private int N = 4;
    private boolean [] mangiare = new boolean[N];
    private final int maxPersoneTavolo = 5;
    private final int maxPersone = 5*N;
    private int [] personeAlTavolo = new int[N];
    private List<Integer> ordinazione = new LinkedList<>();
    @Override
    protected void entra() throws InterruptedException {
        l.lock();
        try {
            codaFuori.addLast(Thread.currentThread());
            while(!possoEntrare()){
                possoEntrare.await();
            }
            codaFuori.removeFirst();
            personeDentro++;
            int i = scegliTavolo();
            Cliente c = (Cliente)Thread.currentThread();
            c.setTavolo(i);
            personeAlTavolo[i]++;
            System.out.println("Un cliente entra, si siede al tavolo "+i);
            if(personeAlTavolo[i] == maxPersoneTavolo){
                System.out.println("Ci sono tutti al tavolo "+i+", sveglio il pizzaiolo");
                ordinazione.addLast(i);
                possoPreparare.signalAll();
            }
            possoEntrare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private int scegliTavolo() {
        for (int i = 0; i < N; i++) {
            if(personeAlTavolo[i] < maxPersoneTavolo){
                return i;
            }
        }
        return -1;
    }

    private boolean possoEntrare() {
        return codaFuori.getFirst().equals(Thread.currentThread()) && personeDentro < maxPersone;
    }



    @Override
    protected void mangiaPizza() throws InterruptedException {
        l.lock();
        try {
            Cliente c = (Cliente) Thread.currentThread();
            while(!mangiare[c.getTavolo()]){
                possoMangiare.await();
            }
            personeDentro--;
            personeAlTavolo[c.getTavolo()]--;
            System.out.println("Un cliente esce");
            if(personeAlTavolo[c.getTavolo()] == 0){
                mangiare[c.getTavolo()] = false;
                System.out.println("Tutti i clienti del tavolo "+c.getTavolo()+" sono usciti");
                possoEntrare.signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void preparaPizza() throws InterruptedException {
        l.lock();
        try {
            while(!possoPreparare()){
                possoPreparare.await();
            }
            System.out.println("Il pizzaiolo ha preparato la pizza, ora la serve");
        }finally {
            l.unlock();
        }
    }

    private boolean possoPreparare() {
        return !ordinazione.isEmpty();
    }

    @Override
    protected void serviPizza() {
        l.lock();
        try {
            System.out.println("Il pizzaiolo serve la pizza al tavolo "+ordinazione.getFirst());
            mangiare[ordinazione.removeFirst()] = true;
            possoMangiare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Pizzeria p = new PizzeriaLC();
        p.test(60);
    }
}
