package Pizzeriaaaaaa;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PizzeriaLC extends Pizzeria{
    private Lock l = new ReentrantLock();
    private Condition possoEntrare = l.newCondition();
    private List<Thread> attesaFifo = new LinkedList<>();
    private Condition possoMangiare = l.newCondition();
    private Condition possoPreparare = l.newCondition();
    private boolean inServizio;
    private int Ntavoli = 3;
    private boolean []mangia = new boolean[Ntavoli];
    private int [] personeAttuali = new int[Ntavoli];

    private List<Integer> ordinazioni = new LinkedList<>();

    @Override
    protected void entra() throws InterruptedException {
        l.lock();
        try {
            attesaFifo.addLast(Thread.currentThread());
            while(!possoEntrare()){
                possoEntrare.await();
            }
            int index = scegliTavolo();
            System.out.println("Entra una persona");
            attesaFifo.removeFirst();
            Cliente c = (Cliente)Thread.currentThread();
            c.setTavolo(index);
            personeAttuali[index]++;
            if(personeAttuali[index] == maxPersone){
                System.out.println("Ci siamo tutti al tavolo "+index+", sveglio il pizzaiolo");
                ordinazioni.addLast(index);
                possoPreparare.signal();
            }
        }finally {
            l.unlock();
        }
    }

    private int scegliTavolo() {
        for (int i = 0; i < personeAttuali.length; i++) {
            if(personeAttuali[i] < maxPersone){
                return i;
            }
        }
        return -1;
    }

    private boolean possoEntrare() {
        if(!attesaFifo.getFirst().equals(Thread.currentThread())){
            return false;
        }
        for (int i = 0; i < personeAttuali.length; i++) {
            if(personeAttuali[i] < maxPersone){
                //System.out.println("Esiste un tavolo libero");
                return true;
            }
        }
        return false;
    }

    @Override
    protected void mangiaPizza() throws InterruptedException {
        l.lock();
        try {
            Cliente c = (Cliente) Thread.currentThread();
            while(!mangia[c.getTavolo()]){
                possoMangiare.await();
            }
            System.out.println("Un cliente mangia la pizza al tavolo "+c.getTavolo()+" e se ne va");
            personeAttuali[c.getTavolo()]--;
            if(personeAttuali[c.getTavolo()] == 0){
                System.out.println("Tutti i clienti del tavolo "+c.getTavolo()+" se ne sono andati, permetto ad altri clienti di entrare");
                possoEntrare.signalAll();
                mangia[c.getTavolo()] = false;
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
            System.out.println("Il pizzaiolo prepara la pizza");
        }finally {
            l.unlock();
        }
    }

    private boolean possoPreparare() {
        return !inServizio && !ordinazioni.isEmpty();
    }

    @Override
    protected void serviPizza() throws InterruptedException {
        l.lock();
        try {
            System.out.println("Il pizzaiolo serve la pizza al tavolo "+ordinazioni.getFirst());
            mangia[ordinazioni.removeFirst()] = true;
            possoMangiare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Pizzeria p = new PizzeriaLC();
        p.test(15);
    }
}
