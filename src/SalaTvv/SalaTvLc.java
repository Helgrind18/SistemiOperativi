package SalaTvv;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SalaTvLc extends SalaTv {
    private Lock l = new ReentrantLock();
    private Condition possoEntrare = l.newCondition();
    private Condition[] attesaCanale = new Condition[numCanali + 1];
    private List<Thread> entrataFifo = new LinkedList<>();

    public SalaTvLc() {
        for (int i = 0; i < attesaCanale.length; i++) {
            attesaCanale[i] = l.newCondition();
        }
    }

    private int[] personeCheGuardanoCanale = new int[numCanali + 1];
    private int canaleTrasmesso = 0;
    private Random random = new Random();
    private final int min = 1;

    @Override
    protected int scegli() throws InterruptedException {
        l.lock();
        try {
            int scelta = random.nextInt(numCanali) + min;
            //System.out.println("Scelta = "+scelta);
            return scelta;
        } finally {
            l.unlock();
        }
    }

    @Override
    protected void entra() throws InterruptedException {
        l.lock();
        try {
            entrataFifo.addLast(Thread.currentThread());
            while (!possoEntrare()) {
                possoEntrare.await();
            }
            entrataFifo.removeFirst();
            personeAttuali++;
            Persona p = (Persona) Thread.currentThread();
            personeCheGuardanoCanale[p.getCanale()]++;
            System.out.println("Persone attuali: " + personeAttuali);
            if (personeAttuali == 1 || p.getCanale() == canaleTrasmesso) {
                canaleTrasmesso = p.getCanale();
                System.out.println("Proseguo la visione del canaleTrasmesso: "+canaleTrasmesso+" assieme ad altre "+personeCheGuardanoCanale[canaleTrasmesso]+" persone");
                return;
            }
            System.out.println("Non posso guardare il canale "+p.getCanale()+" perchè è attualmente in riproduzione il canale "+canaleTrasmesso);
            attesaCanale[p.getCanale()].await();
        } finally {
            l.unlock();
        }
    }

    private boolean possoEntrare() {
        return personeAttuali < maxPersone && entrataFifo.getFirst().equals(Thread.currentThread());
    }

    @Override
    protected void esce() throws InterruptedException {
        l.lock();
        try {
            Persona p = (Persona) Thread.currentThread();
            personeCheGuardanoCanale[p.getCanale()]--;
            System.out.println("Una persona ha finito di guardare il canale "+p.getCanale());
            personeAttuali--;
            if(personeCheGuardanoCanale[p.getCanale()] == 0){
                System.out.println("Tutte le persone hanno finito di guardare il canale "+p.getCanale()+" adesso vado alla ricerca del canale con più attese --> "+ Arrays.toString(personeCheGuardanoCanale));
                sbloccaCanale();
            }
            possoEntrare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private void sbloccaCanale() {
        l.lock();
        try {
            int index = -1;
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < personeCheGuardanoCanale.length; i++) {
                if(personeCheGuardanoCanale[i] > max){
                    max = personeCheGuardanoCanale[i];
                    index = i;
                }
            }
            canaleTrasmesso = index;
            System.out.println("Il prossimo canale ad essere trasmesso sarà: "+canaleTrasmesso);
            attesaCanale[canaleTrasmesso].signalAll();
            return;
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        SalaTv s = new SalaTvLc();
        s.test(100);
    }
}
