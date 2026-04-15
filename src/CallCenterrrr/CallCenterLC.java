package CallCenterrrr;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CallCenterLC extends CallCenter{
    private Lock l = new ReentrantLock();
    private Condition possoRichiedereAssistenza = l.newCondition();
    private Condition [] possoFornireAssistenza = new Condition[numOperatori];
    private Condition [] possoTerminareChiamata = new Condition[numOperatori];
    private Condition [] possoChiamareProssimoCliente = new Condition[numOperatori];

    private boolean [] operatoreLibero = new boolean[numOperatori];
    private boolean [] possoFornire = new boolean[numOperatori];
    private boolean [] possoTerminare = new boolean[numOperatori];
    private boolean [] possoChiamare = new boolean[numOperatori];
    private LinkedList<Thread> coda = new LinkedList<>();

    public CallCenterLC() {
        for (int i = 0; i < numOperatori; i++) {
            possoFornireAssistenza[i] = l.newCondition();
            possoTerminareChiamata[i] = l.newCondition();
            possoChiamareProssimoCliente[i] = l.newCondition();
            operatoreLibero[i] = true;
        }
    }

    @Override
    protected void richiediAssistenza() throws InterruptedException {
        l.lock();
        try {
            coda.addLast(Thread.currentThread());
            //System.out.println("Entra un cliente ");
            while(!possoRichiedere(Thread.currentThread())){
                possoRichiedereAssistenza.await();
            }
            Cliente curr = (Cliente) Thread.currentThread();
            associaOperatore(curr);
            System.out.println("Ho associato un operatore al cliente, ora lo sveglio");
            possoFornire[curr.getOperatoreAssociato()] = true;
            possoFornireAssistenza[curr.getOperatoreAssociato()].signalAll();
        }finally {
            l.unlock();
        }
    }

    private void associaOperatore(Cliente curr) {
        for(Operatore o : setOperatore){
            if(operatoreLibero[o.getNumOperatore()]){
                curr.setOperatoreAssociato(o.getNumOperatore());
                return;
            }
        }
        return;
    }

    private boolean possoRichiedere(Thread curr) {
        return coda.getFirst().equals(curr) && esisteOperatoreLibero();
    }

    private boolean esisteOperatoreLibero() {
        for(Operatore o : setOperatore){
            System.out.println("operatoreLibero["+o.getNumOperatore()+"] = "+operatoreLibero[o.getNumOperatore()]);
            if(operatoreLibero[o.getNumOperatore()]){
                return true;
            }
        }
        return false;
    }

    @Override
    protected void fornisciAssistenza() throws InterruptedException {
        l.lock();
        try {
            Operatore o = (Operatore) Thread.currentThread();
            while(!possoFornire[o.getNumOperatore()]){
                possoFornireAssistenza[o.getNumOperatore()].await();
            }
            operatoreLibero[o.getNumOperatore()] = false;
            possoTerminare[o.getNumOperatore()] = true;
            possoTerminareChiamata[o.getNumOperatore()].signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void terminaChiamata() throws InterruptedException {
        l.lock();
        try {
            Cliente curr = (Cliente) Thread.currentThread();
            while(!possoTerminare[curr.getOperatoreAssociato()]){
                possoTerminareChiamata[curr.getOperatoreAssociato()].await();
            }
            possoTerminare[curr.getOperatoreAssociato()] = false;
            System.out.println("Io cliente applico la soluzione proposta ed esco");
            TimeUnit.SECONDS.sleep(5);
            possoChiamare[curr.getOperatoreAssociato()] = true;
            possoChiamareProssimoCliente[curr.getOperatoreAssociato()].signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            Operatore o = (Operatore) Thread.currentThread();
            while(!possoChiamare[o.getNumOperatore()]){
                possoChiamareProssimoCliente[o.getNumOperatore()].await();
            }
            possoChiamare[o.getNumOperatore()] = false;
            operatoreLibero[o.getNumOperatore()] = true;
            possoRichiedereAssistenza.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        CallCenter cc = new CallCenterLC();
        cc.test(20,50);
    }
}
