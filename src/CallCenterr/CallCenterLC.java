package CallCenterr;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CallCenterLC extends CallCenter {
    private Lock l = new ReentrantLock();
    private Condition possoRichiedere = l.newCondition();
    private Condition[] possoFornireAssistenza = new Condition[MOperatori];
    private Condition[] possoTerminareChiamata = new Condition[MOperatori];
    private Condition[] possoChiamareCliente = new Condition[MOperatori];
    private boolean [] eLibero = new boolean[MOperatori];
    private boolean [] terminaCall = new boolean[MOperatori];
    private List<Thread> richiesteOperatori = new LinkedList<>();

    private Map<Operatore,Thread> opT = new HashMap<>();
    private Map<Thread,Operatore> Top = new HashMap<>();
    public CallCenterLC(){
        for (int i = 0; i < possoFornireAssistenza.length; i++) {
            possoFornireAssistenza[i] = l.newCondition();
            possoTerminareChiamata[i] = l.newCondition();
            possoChiamareCliente[i] = l.newCondition();
            clientiServiti[i] = 0;
            eLibero[i] = true;
            terminaCall[i] = false;
        }
    }
    @Override
    public void richiediAssistenza() throws InterruptedException {
        l.lock();
        try {
            richiesteOperatori.addLast(Thread.currentThread());
            while(!possoRichiedereAssistenza(Thread.currentThread())){
                possoRichiedere.await();
            }
            for(Condition c: possoFornireAssistenza){
                c.signal();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoRichiedereAssistenza(Thread t) {
        return richiesteOperatori.getFirst().equals(t) && operatoreLibero();
    }

    private boolean operatoreLibero() {
        for (int i = 0; i < eLibero.length; i++) {
            if(eLibero[i]) return true;
        }
        return false;
    }

    @Override
    public void fornisciAssistenza() throws InterruptedException {
        l.lock();
        try {
            Operatore o = (Operatore) Thread.currentThread();
            while(!possoFornireAssistenza(o)){
                possoFornireAssistenza[o.getIdOperatore()].await();
            }
            Thread cliente = richiesteOperatori.removeFirst();
            opT.put(o,cliente);
            Top.put(cliente,o);
            //System.out.println("OPT "+opT );
            //System.out.println("Top = "+Top);
            eLibero[o.getIdOperatore()] = false;
            terminaCall[o.getIdOperatore()] = true;
            for(Condition c: possoTerminareChiamata){
                c.signal();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoFornireAssistenza(Operatore o) {
        return !richiesteOperatori.isEmpty() && eLibero[o.getIdOperatore()];
    }

    @Override
    public void terminaChiamata() throws InterruptedException {
        l.lock();
        try {
            Operatore associato = Top.get(Thread.currentThread());
            while(!terminaCall[associato.getIdOperatore()]){
                possoTerminareChiamata[associato.getIdOperatore()].await();
            }
            clientiServiti[associato.getIdOperatore()]++;
            System.out.println("Clienti Serviti = "+ Arrays.toString(clientiServiti));
            Top.remove(Thread.currentThread());
            terminaCall[associato.getIdOperatore()] = false;
            eLibero[associato.getIdOperatore()] = true;
            for(Condition c: possoChiamareCliente){
                c.signal();
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    public void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            Operatore o = (Operatore) Thread.currentThread();
            while(!eLibero[o.getIdOperatore()]){
                possoChiamareCliente[o.getIdOperatore()].await();
            }
            opT.remove(o);
            if(clientiServiti[o.getIdOperatore()] == maxClientiDaServire){
                System.out.println("Pausa caffè per l'operatore "+o.getIdOperatore());
                TimeUnit.SECONDS.sleep(5);
            }
            possoRichiedere.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        CallCenter cc = new CallCenterLC();
        cc.test(50,20);
    }
}
