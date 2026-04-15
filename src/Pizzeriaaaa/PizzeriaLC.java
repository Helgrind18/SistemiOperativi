package Pizzeriaaaa;

import jdk.jshell.Snippet;

import java.lang.reflect.GenericSignatureFormatError;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PizzeriaLC extends Pizzeria{
    private Lock l = new ReentrantLock();
    private Condition possoEntrare = l.newCondition();
    private Condition [] possoMangiare = new Condition[NTavoli];
    private Condition possoPreparare = l.newCondition();
    private Condition possoServire = l.newCondition();
    private boolean servizio = false;
    private boolean[] mangiare = new boolean[NTavoli];
    private boolean [] tavoloPieno = new boolean[NTavoli];
    private boolean inPreparazione = false;
    private LinkedList<Thread> fifo = new LinkedList<>();
    private LinkedList<Integer> tavoliDaGestire = new LinkedList<>();
    public PizzeriaLC(){
        for (int i = 0; i < possoMangiare.length; i++) {
            possoMangiare[i] = l.newCondition();
        }
    }
    @Override
    protected void entra() throws InterruptedException {
        l.lock();
        try {
            fifo.addLast(Thread.currentThread());
            int index = scegliTavolo();
            while(!possoEntrare(index)){
                possoEntrare.await();
                index = scegliTavolo();
            }
            personeAttualiTavoli[index]++;
            System.out.println("Entra "+ fifo.removeFirst().getName()+" al tavolo "+index);
            Cliente c = (Cliente) Thread.currentThread();
            c.setTavoloAssociato(index);
            if(personeAttualiTavoli[index] == maxPersone){
                System.out.println("Ci sono tutti al tavolo "+index+" , permetto la preparazione");
                tavoloPieno[index] = true;
                tavoliDaGestire.addLast(index);
                possoPreparare.signal();
            }
            possoEntrare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private int scegliTavolo() {
        int index = -1;
        for (int i = 0; i < NTavoli; i++) {
            if(personeAttualiTavoli[i] < maxPersone){
                return i;
            }
        }
        return index;
    }

    private boolean possoEntrare(int index) {
        return personeAttuali < maxPersone && fifo.getFirst().equals(Thread.currentThread()) && index != -1;
    }

    @Override
    protected void mangiaPizza() throws InterruptedException {
        l.lock();
        try {
            Cliente c = (Cliente) Thread.currentThread();
            while(!mangiare[c.getTavoloAssociato()]){
                possoMangiare[c.getTavoloAssociato()].await();
            }
            System.out.println("Mangia ed esce "+Thread.currentThread().getName()+" dal tavolo "+ c.getTavoloAssociato());
            personeAttualiTavoli[c.getTavoloAssociato()]--;
            if(personeAttualiTavoli[c.getTavoloAssociato()] == 0){
                mangiare[c.getTavoloAssociato()] = false;
                System.out.println("Sono usciti tutti dal tavolo "+c.getTavoloAssociato()+", permetto allora l'entrata ad altre 5 persone ");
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
            while(inPreparazione || tavoliDaGestire.isEmpty()){
                System.out.println("Sono già in preparazione di una pizza");
                possoPreparare.await();
            }
            inPreparazione = true;
            System.out.println("Preparo la pizza ");
            servizio = true;
            possoServire.signal();
        }finally {
            l.unlock();
        }
    }


    @Override
    protected void serviPizza() throws InterruptedException {
        l.lock();
        try {
            while(!servizio){
                possoServire.await();
            }
            int tavolo = tavoliDaGestire.removeFirst();
            System.out.println("Posso servire il tavolo "+tavolo);
            servizio = false;
            mangiare[tavolo] = true;
            possoMangiare[tavolo].signalAll();
            inPreparazione = false;
            possoPreparare.signal();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Pizzeria p = new PizzeriaLC();
        p.test(25);
    }
}
