package UfficioPostaleeeee;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UfficioPostaleLc extends UfficioPostale{
    private Lock l = new ReentrantLock();
    private Condition possoRitirare = l.newCondition();
    private List<Thread> codaRitiro = new LinkedList<>();
    private Condition [] attesa = new Condition[operazione.length()];
    private Condition possoChiamareCliente = l.newCondition();
    private boolean [] operatoreLibero = new boolean[operazione.length()];
    private Condition possoEseguireOperazione = l.newCondition();
    private boolean [] esecuzione = new boolean[operazione.length()];
    private LinkedList<Thread> []atteseSportelli = new LinkedList[operazione.length()];

    public UfficioPostaleLc() {
        for (int i = 0; i < operazione.length(); i++) {
            attesa[i] = l.newCondition();
            atteseSportelli[i] = new LinkedList<>();
            //operatoreLibero[i] = true;
        }
    }

    @Override
    protected boolean ritiraTicket(String operazione) throws InterruptedException {
        l.lock();
        try {
            codaRitiro.addLast(Thread.currentThread());
            while(!possoRitirare()){
                possoRitirare.await();
            }
            codaRitiro.removeFirst();
            if(ticketOperazione.get(operazione) == 0){
                //System.out.println("Sono terminati i ticket per l'operazione "+operazione);
                return false;
            }
            int t = ticketOperazione.get(operazione);
            t--;
            ticketOperazione.put(operazione,t);
            possoRitirare.signalAll();
            possoChiamareCliente.signalAll();
            return true;
        }finally {
            l.unlock();
        }
    }

    private boolean possoRitirare() {
        return codaRitiro.getFirst().equals(Thread.currentThread());
    }

    private int getIndex(String operazione) {
        for (int i = 0; i < super.operazione.length(); i++) {
            if(operazione.equals(""+super.operazione.charAt(i))){
                return i;
            }
        }
        return -1;
    }

    @Override
    protected void attendiSportello(String operazione) throws InterruptedException {
        l.lock();
        try {
            int index = getIndex(operazione);
            atteseSportelli[index].addLast(Thread.currentThread());
            while(!possoEssereServito(index)){
                //System.out.println("Non posso essere ancora servito");
                attesa[index].await();
            }
            operatoreLibero[index] = false;
            esecuzione[index] = true;
            System.out.println("Un cliente di tipo "+operazione+" viene servito ");
            possoEseguireOperazione.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoEssereServito(int index) {
        return operatoreLibero[index] && atteseSportelli[index].getFirst().equals(Thread.currentThread());
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            Impiegato im = (Impiegato) Thread.currentThread();
            int index = getIndex(im.getOp());
            while(!possoChiamareCliente(index)){
                possoChiamareCliente.await();
            }
            operatoreLibero[index] = true;
            System.out.println("L'operatore "+im.getOp()+" è libero, chiama un cliente ");
            attesa[index].signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoChiamareCliente(int index) {
        return !esecuzione[index] && !atteseSportelli[index].isEmpty();
    }

    @Override
    protected void eseguiOperazione() throws InterruptedException {
        l.lock();
        try {
            Impiegato im = (Impiegato) Thread.currentThread();
            int index = getIndex(im.getOp());
            while(!esecuzione[index]){
                possoEseguireOperazione.await();
            }
            System.out.println("L'operatore "+im.getOp()+" esegue un'operazione per il cliente ");
            esecuzione[index] = false;
            operatoreLibero[index] = true;
            atteseSportelli[index].removeFirst();
            possoChiamareCliente.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        UfficioPostale uf = new UfficioPostaleLc();
        uf.test(200);
    }
}
