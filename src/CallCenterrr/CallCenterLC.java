package CallCenterrr;

import java.util.LinkedList;
import java.util.NavigableSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CallCenterLC extends CallCenter{
    private Lock l = new ReentrantLock();
    private Condition possoRichiedereAssistenza = l.newCondition();
    private LinkedList<Thread> codaFifo = new LinkedList<>();
    private Condition [] possoFornireAssistenza = new Condition [N];
    private Condition [] possoChiamareCliente = new Condition [N];
    private Condition [] possoTerminareChiamata = new Condition[N];
    private boolean [] terminazione = new boolean[N];
    private boolean [] chiamata = new boolean[N];
    public CallCenterLC(){
        for (int i = 0; i < N; i++) {
            possoFornireAssistenza[i] = l.newCondition();
            possoChiamareCliente[i] = l.newCondition();
            possoTerminareChiamata[i] = l.newCondition();
            terminazione[i] = false;
            chiamata[i] = false;
        }
    }
    @Override
    protected void richiediAssistenza() throws InterruptedException {
        l.lock();
        try {
            codaFifo.addLast(Thread.currentThread());
            while(!possoRichiedereAssistenza()){
                possoRichiedereAssistenza.await();
            }
            for(Operatore o : OT.keySet()){
                if(o.isLibero()){
                    OT.put(o,codaFifo.removeFirst());
                    o.setLibero(false);
                    Cliente c = (Cliente) Thread.currentThread();
                    c.setIDoperatore(o.getNumOperatore());
                    possoFornireAssistenza[o.getNumOperatore()].signal();
                    break;
                }
            }
            possoRichiedereAssistenza.signalAll();

        }finally {
            l.unlock();
        }
    }

    private boolean possoRichiedereAssistenza() {
        return codaFifo.getFirst().equals(Thread.currentThread()) && operatoreLibero();
    }

    private boolean operatoreLibero() {
        for(Operatore o: OT.keySet()){
            if(o.isLibero()){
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
            while(o.isLibero()){
                possoFornireAssistenza[o.getNumOperatore()].await();
            }
            System.out.println("Ho proposto una soluzione al cliente, ora aspetto che la risolva");
            TimeUnit.SECONDS.sleep(1);
            terminazione[o.getNumOperatore()] = true;
            possoTerminareChiamata[o.getNumOperatore()].signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void terminaChiamata() throws InterruptedException {
        l.lock();
        try {
            Cliente c = (Cliente) Thread.currentThread();
            while(!terminazione[c.getIDoperatore()]){
                possoTerminareChiamata[c.getIDoperatore()].await();
            }
            terminazione[c.getIDoperatore()] = false;
            chiamata[c.getIDoperatore()] = true;
            possoChiamareCliente[c.getIDoperatore()].signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            Operatore o = (Operatore) Thread.currentThread();
            while(!chiamata[o.getNumOperatore()]){
                possoChiamareCliente[o.getNumOperatore()].await();
            }
            chiamata[o.getNumOperatore()] = false;
            System.out.println("L'operatore "+o.getNumOperatore()+" ha finito di parlare con l'utente, ora lo libera ");
            OT.put(o,null);
            o.setLibero(true);
            possoRichiedereAssistenza.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        CallCenter cc = new CallCenterLC();
        cc.test();
    }
}
