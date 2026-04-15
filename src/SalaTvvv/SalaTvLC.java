package SalaTvvv;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SalaTvLC extends SalaTv{
    private Lock l = new ReentrantLock();
    private Condition possoEntrare = l.newCondition();
    private List<Thread> attesaEntrata = new LinkedList<>();
    private Condition possoGuardare = l.newCondition();
    private int [] personeCanale = new int[numCanali+1];
    private boolean [] permessoCanale = new boolean[numCanali+1];
    private int canaleAttuale = 0;
    private final int maxPersone = 30;
    private int personeAttuali;
    @Override
    protected void entra() throws InterruptedException {
        l.lock();
        try {
            attesaEntrata.addLast(Thread.currentThread());
            while(!possoEntrare()){
                possoEntrare.await();
            }
            Persona p = (Persona) Thread.currentThread();
            personeAttuali++;
            personeCanale[p.getCanale()]++;
            attesaEntrata.removeFirst();
            if(personeAttuali == 1 || canaleAttuale == p.getCanale()){
                System.out.println("Entra una persona e continua la visione del canale "+p.getCanale());
                canaleAttuale = p.getCanale();
                permessoCanale[p.getCanale()] = true;
                return;
            }
            System.out.println("Una persona è entrata ma il canale che vuole vedere è "+p.getCanale()+" mentre il canale attuale è "+canaleAttuale);
            while (!possoGuardare()){
                possoGuardare.await();
            }
            System.out.println("Una persona è stata sbloccata e guarderà il canale "+p.getCanale());
        }finally {
            l.unlock();
        }
    }

    private boolean possoGuardare() {
        Persona p = (Persona) Thread.currentThread();
        return permessoCanale[p.getCanale()];
    }

    private boolean possoEntrare() {
        return attesaEntrata.getFirst().equals(Thread.currentThread()) && personeAttuali < maxPersone;
    }

    @Override
    protected void esce() throws InterruptedException {
        l.lock();
        try {
            Persona p = (Persona) Thread.currentThread();
            System.out.println("Una persona ha terminato la visione del canale "+p.getCanale());
            personeCanale[p.getCanale()]--;
            personeAttuali--;
            if(personeCanale[p.getCanale()] == 0){
                System.out.println("Tutti hanno terminato la visione del canale "+canaleAttuale+" sblocco il canale con più persone in attesa --> "+ Arrays.toString(personeCanale));
                permessoCanale[canaleAttuale] = false;
                cambiaCanale();
            }
            possoEntrare.signalAll();
        }finally {
            l.unlock();
        }
    }
    private void cambiaCanale(){
        l.lock();
        try {
            int index = -1;
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < personeCanale.length; i++) {
                if(personeCanale[i] > max){
                    max = personeCanale[i];
                    index = i;
                }
            }
            canaleAttuale = index;
            System.out.println("Il prossimo canale sarà "+canaleAttuale);
            permessoCanale[canaleAttuale] = true;
            possoGuardare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        SalaTv s = new SalaTvLC();
        s.test(100);
    }
}
