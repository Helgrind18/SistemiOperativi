package UfficioPostalee;

import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UfficioPostaleLC extends UfficioPostale{
    private Lock l = new ReentrantLock();
    private LinkedList<Thread> codaFuori = new LinkedList<>();
    private Condition possoRitirare = l.newCondition();
    private Condition devoAttendere = l.newCondition();
    private Condition possoChiamareCliente = l.newCondition();
    private Condition possoEseguireOperazione = l.newCondition();
    private LinkedList<Thread> [] codeSportelli;
    private boolean [] possoEseguire ;
    private boolean [] eLibero;
    public UfficioPostaleLC() {
        codeSportelli = new LinkedList[super.tipoOperazione.length()];
        possoEseguire = new boolean[codeSportelli.length];
        eLibero = new boolean[codeSportelli.length];
        for (int i = 0; i < codeSportelli.length; i++) {
            codeSportelli[i] = new LinkedList<>();
            possoEseguire[i] = false;
            eLibero[i] = true;
        }
    }

    @Override
    public boolean ritiraTicket(String operazione) throws InterruptedException {
        l.lock();
        try {
            if(super.ticketOperazione.get(operazione) == 0){
                return false;
            }
            codaFuori.addLast(Thread.currentThread());
            System.out.println("Coda fuori "+codaFuori);
            while(!codaFuori.getFirst().equals(Thread.currentThread())){
                if(super.ticketOperazione.get(operazione) == 0){
                    return false;
                }
                possoRitirare.await();
            }
            ticketOperazione.put(operazione,ticketOperazione.get(operazione)-1);
            int index = getIndex(operazione);
            codeSportelli[index].addLast(codaFuori.removeFirst());
            //System.out.println(codeSportelli[index]);
            devoAttendere.signalAll();
            return true;
        }finally {
            l.unlock();
        }
    }
    private int getIndex(String operazione){
        int index = -1;
        for (int i = 0; i < tipoOperazione.length(); i++) {
            String op = ""+tipoOperazione.charAt(i);
            if(op.equals(operazione)){
                index = i;
                break;
            }
        }
        return index;
    }
    @Override
    public void attendiSportello(String operazione) throws InterruptedException {
        l.lock();
        try {
            int index = getIndex(operazione);
            while(!codeSportelli[index].getFirst().equals(Thread.currentThread())){
                devoAttendere.await();
            }
            codeSportelli[index].removeFirst();
            possoEseguire[index] = true;
            eLibero[index] = false;
            possoEseguireOperazione.signalAll();
            possoRitirare.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            Impiegato im = (Impiegato) Thread.currentThread();
            int index = getIndex(im.getOp());
            while(!eLibero[index]){
                possoChiamareCliente.await();
            }
            System.out.println("Chiamo il prossimo cliente della coda "+index+" -> "+codeSportelli[index]);
            devoAttendere.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void eseguiOperazione() throws InterruptedException {
        l.lock();
        try {
            Impiegato im = (Impiegato) Thread.currentThread();
            int index = getIndex(im.getOp());
            while(!possoEseguire[index]){
                possoEseguireOperazione.await();
            }
            eLibero[index] = true;
            possoEseguire[index] = false;
            attendi(im.getOp());
            possoChiamareCliente.signalAll();
        }finally {
            l.unlock();
        }
    }

    private void attendi(String operazione) throws InterruptedException{
        if(operazione.equals("A")){
            TimeUnit.SECONDS.sleep(3);
            return;
        }
        if(operazione.equals("B")){
            TimeUnit.SECONDS.sleep(5);
            return;
        }
        TimeUnit.SECONDS.sleep(7);
        return;
    }

    public static void main(String[] args) throws InterruptedException {
        UfficioPostale uf = new UfficioPostaleLC();
        uf.test(200);
    }
}
