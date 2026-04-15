package CallCenter;

import javax.print.attribute.standard.NumberOfDocuments;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CallCenterLC extends CallCenter{
    private Lock l = new ReentrantLock();
    private Condition possoFornireAssistenza = l.newCondition();
    private boolean [] operatoreLibero = new boolean[NOperatori];
    private LinkedList<Thread> clientiInCoda = new LinkedList<>();
    private Condition possoRichiedereAssistenza = l.newCondition();
    private Condition possoTerminareChiamata = l.newCondition();
    private boolean [] terminaChiamata = new boolean[NOperatori];
    private Condition possoChiamareAltroCliente = l.newCondition();
    private Map<Thread,Integer> matching = new HashMap<>();
    public CallCenterLC(){
        super();
        for (int i = 0; i < NOperatori; i++) {
           // possoFornireAssistenza[i] = l.newCondition();
           // possoTerminareChiamata[i] = l.newCondition();
           // possoChiamareAltroCliente[i] = l.newCondition();
            terminaChiamata[i] = false;
            operatoreLibero[i] = true;
        }
    }

    @Override
    public void richiediAssistenza() throws InterruptedException {
        l.lock();
        try {
            clientiInCoda.addLast(Thread.currentThread());
            while(!clientiInCoda.getFirst().equals(Thread.currentThread()) && !almenoUnoLibero()){
                possoRichiedereAssistenza.await();
            }
            clientiInCoda.removeFirst();
            matching.put(Thread.currentThread(), -1); // con -1 indichiamo che non sia associato a nessun operatore
            possoFornireAssistenza.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean almenoUnoLibero() {
        for (int i = 0; i < operatoreLibero.length; i++) {
            if(operatoreLibero[i]){
                return true;
            }
        }
        return false;
    }

    @Override
    public void fornisciAssistenza() throws InterruptedException {
        l.lock();
        try {
            Operatore curr = (Operatore) Thread.currentThread();
            while(!operatoreLibero[curr.getI()]){
                possoFornireAssistenza.await();
            }
            operatoreLibero[curr.getI()] = false;
            for (Thread t: matching.keySet()){
                if(matching.get(t) < 0){
                    matching.put(t,curr.getI());
                    break;
                }
            }
            System.out.println("AAAAA "+matching);
            System.out.println("L'operatore "+curr.getI()+" fornisce assistenza");
            terminaChiamata[curr.getI()] = true;
            possoTerminareChiamata.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void terminaChiamata() throws InterruptedException {
        l.lock();
        try {
            int i = -1;
            for (Thread t : matching.keySet()){
                if(t.equals(Thread.currentThread())){
                    i = matching.get(t);
                    while(!terminaChiamata[i]){
                        possoTerminareChiamata.await();
                    }
                    break;
                }
            }
            operatoreLibero[i] = true;
            terminaChiamata[i] = false;
            matching.remove(Thread.currentThread());
            possoChiamareAltroCliente.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            Operatore curr = (Operatore) Thread.currentThread();
            while(!operatoreLibero[curr.getI()]){
                possoChiamareAltroCliente.await();
            }
            System.out.println("L'operatore ha esaurito il cliente");
            possoRichiedereAssistenza.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        CallCenter cc = new CallCenterLC();
        cc.test();
    }
}
