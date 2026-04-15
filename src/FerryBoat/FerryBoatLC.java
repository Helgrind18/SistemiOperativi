package FerryBoat;
import java.util.LinkedList;
import java.util.Stack;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FerryBoatLC extends FerryBoat{
    private Lock l = new ReentrantLock();
    private Condition possoSalire = l.newCondition();
    private Condition possoParcheggiare = l.newCondition();
    private Condition possoImbarcare = l.newCondition();
    private Condition possoTerminare = l.newCondition();
    private Stack<Thread> macchineInTraghetto = new Stack<>();
    private LinkedList<Thread> macchineInCoda = new LinkedList<>();
    private boolean permessoSalita;
    private boolean permessoParcheggio;
    @Override
    public void sali() throws InterruptedException {
        l.lock();
        try {
            macchineInCoda.addLast(Thread.currentThread());
            while(!possoSalire()){
                possoSalire.await();
            }
            System.out.println("Faccio salire "+Thread.currentThread().getName()+" perchè "+macchineInCoda.getFirst().getName());
            permessoSalita = false;
            permessoParcheggio = true;
            possoParcheggiare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoSalire() {
        return macchineInCoda.getFirst().equals(Thread.currentThread()) && permessoSalita;
    }

    @Override
    public void parcheggiatiEScendi() throws InterruptedException {
        l.lock();
        try {
            while(!permessoParcheggio){
                possoParcheggiare.await();
            }
            macchineInTraghetto.push(macchineInCoda.removeFirst());
            System.out.println("Macchine in traghetto "+macchineInTraghetto);
            permessoParcheggio = false;
            if(macchineInTraghetto.size() == capienzaMassima){
                System.out.println("Allora le faccio scendere ");
                possoTerminare.signal();
                return;
            }
            possoImbarcare.signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void imbarca() throws InterruptedException {
        l.lock();
        try {
            while(macchineInTraghetto.size() == capienzaMassima){
                possoImbarcare.await();
            }
            permessoSalita = true;
            possoSalire.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void terminaTraghettata() throws InterruptedException {
        l.lock();
        try {
            while (macchineInTraghetto.size() != capienzaMassima){
                possoTerminare.await();
            }
            while(!macchineInTraghetto.isEmpty()){
                System.out.println("Esce: "+macchineInTraghetto.pop());
            }
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        FerryBoat fb = new FerryBoatLC();
        fb.test(15);
    }

}
