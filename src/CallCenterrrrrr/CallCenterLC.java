package CallCenterrrrrr;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CallCenterLC extends CallCenter{
    private Lock l = new ReentrantLock();
    private Condition possoRichiedereAssistenza = l.newCondition();
    private List<Thread> codaFifo = new LinkedList<>();
    private Condition possoFornireAssistenza = l.newCondition();
    private Condition possoTerminareChiamata = l.newCondition();
    private Condition possoChiamareCliente = l.newCondition();
    private boolean [] operatoreLibero = new boolean[numOperatori];
    private boolean [] terminaChiamata = new boolean[numOperatori];
    private boolean [] chiama = new boolean[numOperatori];
    public CallCenterLC() {
        for (int i = 0; i < operatoreLibero.length; i++) {
            operatoreLibero[i] = true;
        }
    }

    @Override
    protected void richiediAssistenza() throws InterruptedException {
        l.lock();
        try {
            codaFifo.addLast(Thread.currentThread());
            while(!possoChiedereAssistenza()){
                possoRichiedereAssistenza.await();
            }
            Cliente c = (Cliente) codaFifo.removeFirst();
            trovaOperatore(c);
            operatoreLibero[c.getOperatoreAssociato()] = false;
            possoFornireAssistenza.signalAll();
        }finally {
            l.unlock();
        }
    }

    private void trovaOperatore(Cliente c) {
        for (int i = 0; i < operatoreLibero.length; i++) {
            if(operatoreLibero[i]){
                c.setOperatoreAssociato(i);
                return;
            }
        }
    }

    private boolean possoChiedereAssistenza() {
        return codaFifo.getFirst().equals(Thread.currentThread()) && esisteLibero();
    }

    private boolean esisteLibero() {
        for (int i = 0; i < operatoreLibero.length; i++) {
            if(operatoreLibero[i]) return true;
        }
        return false;
    }

    @Override
    protected void fornisciAssistenza() throws InterruptedException {
        l.lock();
        try {
            Operatore o = (Operatore) Thread.currentThread();
            while(operatoreLibero[o.getNumero()]){
                possoFornireAssistenza.await();
            }
            terminaChiamata[o.getNumero()] = true;
            possoTerminareChiamata.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void terminaChiamata() throws InterruptedException {
        l.lock();
        try {
            Cliente c =(Cliente) Thread.currentThread();
            while(!terminaChiamata[c.getOperatoreAssociato()]){
                possoTerminareChiamata.await();
            }
            terminaChiamata[c.getOperatoreAssociato()] = false;
            chiama[c.getOperatoreAssociato()] = true;
            possoChiamareCliente.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            Operatore o = (Operatore) Thread.currentThread();
            while(!chiama[o.getNumero()]){
                possoChiamareCliente.await();
            }
            chiama[o.getNumero()] = false;
            operatoreLibero[o.getNumero()] = true;
            possoRichiedereAssistenza.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        CallCenter c = new CallCenterLC();
        c.test(5,50);
    }
}
