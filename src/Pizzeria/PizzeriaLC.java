package Pizzeria;

import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PizzeriaLC extends Pizzeria{
    private Lock l = new ReentrantLock();
    private Condition possoEntrare = l.newCondition();
    private Condition iniziaPreparazione = l.newCondition();
    private Condition iniziaAMangiare = l.newCondition();

    private LinkedList<Thread> coda = new LinkedList<>();
    private boolean servizio = false;
    private boolean preparazione = true;
    private Condition possoServire = l.newCondition();
    private LinkedList<Thread> sala = new LinkedList<>();
    @Override
    public void entra() throws InterruptedException {
        l.lock();
        try {
            coda.addLast(Thread.currentThread());
            System.out.println("CODA = "+coda);
           // System.out.println("Coda per entrare "+coda);
            while(!possoEntrare()){
                System.out.println("Non è il turno del cliente "+Thread.currentThread()+" coda = "+coda+" sala = "+sala);
                possoEntrare.await();
            }
          //  System.out.println("Cliente "+Thread.currentThread());
          //  System.out.println("coda = "+coda);
            sala.add(coda.removeFirst());
          //  System.out.println("Sala = "+sala);
            iniziaPreparazione.signal();
        }finally {
            l.unlock();
        }
    }

    private boolean possoEntrare() {
        return sala.size() < 5 && coda.getFirst().equals(Thread.currentThread());
    }


    @Override
    public void mangiaPizza() throws InterruptedException {
        l.lock();
        try {
            while(!servizio){
                iniziaAMangiare.await();
            }
            System.out.println("Sala "+sala);
            if(!sala.isEmpty()){
                sala.removeFirst();
            }
            else {
                System.out.println("Sblocco prep "+sala);
                preparazione = true;
            }
            possoEntrare.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void preparaPizza() throws InterruptedException {
        l.lock();
        try {
            System.out.println((preparazione) +" "+( sala.size() == 5)+" "+sala);
            while(!possoPrearare()){
                System.out.println((preparazione) +" BBB "+ sala);
                iniziaPreparazione.await();
            }
            System.out.println((preparazione) +" AAAA "+sala);
            servizio = true;
            possoServire.signal();
        }finally {
            l.unlock();
        }
    }

    private boolean possoPrearare() {
        return preparazione && sala.size() == 5;
    }


    @Override
    public void serviPizza() throws InterruptedException {
        l.lock();
        try {
            System.out.println("Servizio = "+servizio);
            while (!servizio){
                possoServire.await();
            }
            System.out.println("I clienti possono iniziare a mangiare");
            preparazione = false;
            System.out.println("Cambio preparazione = "+preparazione);
            iniziaAMangiare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Pizzeria p = new PizzeriaLC();
        p.test(10);
    }
}
