package CallCenterrrrrrrr;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CallCenterLC extends CallCenter{
    private Lock l = new ReentrantLock();
    private Condition possoRichiedereAssistenza = l.newCondition();
    private List<Thread> codaattesa = new LinkedList<>();
    private Condition possoChiamareCliente = l.newCondition();
    private Condition possoFornireAssistenza = l.newCondition();
    private Condition possoTerminareChiamata = l.newCondition();
    private boolean [] operatoreOccupato = new boolean[operatori];
    private boolean [] termina = new boolean[operatori];

    @Override
    protected void richiediAssistenza() throws InterruptedException {
        l.lock();
        try {
            codaattesa.addLast(Thread.currentThread());
            while (!possoRichiedere()){
                possoRichiedereAssistenza.await();
            }
            codaattesa.removeFirst();
            Cliente c = (Cliente) Thread.currentThread();
            c.setOperatoreAssociato(cercaOperatoreLibero());
            possoFornireAssistenza.signalAll();
        }finally {
            l.unlock();
        }
    }

    private int cercaOperatoreLibero() {
        for (int i = 0; i < operatori; i++) {
            if(!operatoreOccupato[i]){
                operatoreOccupato[i] = true;
                return i;
            }
        }
        return -1;
    }

    private boolean possoRichiedere() {
        return codaattesa.getFirst().equals(Thread.currentThread()) && esisteOperatoreLibero();
    }

    private boolean esisteOperatoreLibero() {
        for (int i = 0; i < operatoreOccupato.length; i++) {
            if(!operatoreOccupato[i]){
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
            while (!operatoreOccupato[o.getNumero()]){
                possoFornireAssistenza.await();
            }
            System.out.println("L'operatore "+o.getNumero()+" fonirà assistenza ad un cliente ");
            termina[o.getNumero()] = true;
            possoTerminareChiamata.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void terminaChiamata() throws InterruptedException {
        l.lock();
        try {
            Cliente c = (Cliente) Thread.currentThread();
            while(!termina[c.getOperatoreAssociato()]){
                possoTerminareChiamata.await();
            }
            System.out.println("Il cliente associato all'operatore "+c.getOperatoreAssociato()+ " ha applicato la soluzione ed esce");
            termina[c.getOperatoreAssociato()] = false;
            operatoreOccupato[c.getOperatoreAssociato()] = false;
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
            while (operatoreOccupato[o.getNumero()]){
                possoChiamareCliente.await();
            }
            System.out.println("L'operatore "+o.getNumero()+" chiama un altro cliente");
            operatoreOccupato[o.getNumero()] = false;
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
