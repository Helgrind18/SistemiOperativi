package UfficioPostaleeeeee;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UfficioPostaleLC extends UfficioPostale{
    private Lock l = new ReentrantLock();
    private Condition possoRitirare = l.newCondition();
    private List<Thread> attesaFuori = new LinkedList<>();
    private Condition attesaSportello = l.newCondition();
    private Condition chiamoCliente = l.newCondition();
    private List<Thread> [] codaSportello = new LinkedList[operazione.length()];
    private boolean [] inEsecuzione = new boolean[operazione.length()];
    public UfficioPostaleLC() {
        for (int i = 0; i < codaSportello.length; i++) {
            codaSportello[i] = new LinkedList<>();
        }
    }

    @Override
    protected boolean ritiraTicket(String operazione) throws InterruptedException {
        l.lock();
        try {
            attesaFuori.addLast(Thread.currentThread());
            while(!possoRitirare()){
                possoRitirare.await();
            }
            attesaFuori.removeFirst();
            int index = getIndex(operazione);
            if(ticketOperazione[index] == 0){
                return false;
            }
            ticketOperazione[index]--;
            chiamoCliente.signalAll();
            possoRitirare.signalAll();
            return true;
        }finally {
            l.unlock();
        }
    }

    private boolean possoRitirare() {
        return attesaFuori.getFirst().equals(Thread.currentThread());
    }

    @Override
    protected void attendiSportello(String operazione) throws InterruptedException {
        l.lock();
        try {
            int index = getIndex(operazione);
            codaSportello[index].addLast(Thread.currentThread());
            while(!possoEssereServito(index)){
                attesaSportello.await();
            }
            System.out.println("Un cliente dell'operazione "+operazione+" viene servito ed esce");
            inEsecuzione[index] = false;
            codaSportello[index].removeFirst();
            chiamoCliente.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoEssereServito(int index) {
        return codaSportello[index].getFirst().equals(Thread.currentThread()) && inEsecuzione[index];
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            while(!possoChiamareCliente()){
                chiamoCliente.await();
            }
            Impiegato im = (Impiegato) Thread.currentThread();
            System.out.println("L'operatore "+im.getOp()+" chiama un cliente ");
        }finally {
            l.unlock();
        }
    }

    private boolean possoChiamareCliente() {
        Impiegato im = (Impiegato) Thread.currentThread();
        int index = getIndex(im.getOp());
        return !inEsecuzione[index] && !codaSportello[index].isEmpty();
    }

    @Override
    protected void eseguiOperazione() throws InterruptedException {
        l.lock();
        try {
            Impiegato im = (Impiegato) Thread.currentThread();
            int index = getIndex(im.getOp());
            inEsecuzione[index] = true;
            attesaSportello.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        UfficioPostale uf = new UfficioPostaleLC();
        uf.test(100);
    }
}
