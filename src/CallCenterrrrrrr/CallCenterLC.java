package CallCenterrrrrrr;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CallCenterLC extends CallCenter{
    private Lock l = new ReentrantLock();
    private Condition possoRichiedereAssistenza = l.newCondition();
    private Condition possoFornireAssistenza = l.newCondition();
    private Condition possoTerminareChiamata = l.newCondition();
    private Condition possoChiamareCliente = l.newCondition();
    private List<Thread> attesaFifo = new LinkedList<>();
    private boolean [] operatoreLibero = new boolean[numOperatori];
    private boolean [] terminazione = new boolean[numOperatori];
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
            attesaFifo.addLast(Thread.currentThread());
            while(!possoRichiedereAssistenza()){
                possoRichiedereAssistenza.await();
            }
            attesaFifo.removeFirst();
            int index = getOperatore();
            Cliente c = (Cliente) Thread.currentThread();
            c.setTipo(index);
            operatoreLibero[index] = false;
            System.out.println("Il cliente associato all'operatore "+index+" ha richiesto e ottenuto assistenza");
            possoFornireAssistenza.signalAll();
        }finally {
            l.unlock();
        }
    }

    private int getOperatore() {
        for (int i = 0; i < operatoreLibero.length; i++) {
            if(operatoreLibero[i]){
                return i;
            }
        }
        return -1;
    }

    private boolean possoRichiedereAssistenza() {
        return attesaFifo.getFirst().equals(Thread.currentThread()) && esisteOperatoreLibero();
    }

    private boolean esisteOperatoreLibero() {
        for (int i = 0; i < operatoreLibero.length; i++) {
            if(operatoreLibero[i]){
                return true;
            }
        }
        return false;
    }

    private int p = 0;
    private Random random = new Random();
    @Override
    protected void fornisciAssistenza() throws InterruptedException {
        l.lock();
        try {
            Operatore o = (Operatore) Thread.currentThread();
            while(operatoreLibero[o.getTipo()]){
                possoFornireAssistenza.await();
            }
            p = random.nextInt(101);
            System.out.println(p);
            if(p < 70){
                System.out.println("Soluzione non corretta");
                TimeUnit.SECONDS.sleep(5);
            }
            terminazione[o.getTipo()] = true;
            System.out.println("L'operatore "+o.getTipo()+" ha fornito assistenza");
            possoTerminareChiamata.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoFornireAssistenza(int tipo) {
        return operatoreLibero[tipo];
    }

    @Override
    protected void terminaChiamata() throws InterruptedException {
        l.lock();
        try {
            Cliente c = (Cliente) Thread.currentThread();
            while(!terminazione[c.getTipo()]){
                possoTerminareChiamata.await();
            }
            terminazione[c.getTipo()] = false;
            System.out.println("Il cliente associato all'operatore "+ c.getTipo()+" ha applicato una soluzione, ora termina la chiamata e permette all'operatore di chiamare un nuovo cliente");
            chiama[c.getTipo()] = true;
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
            while(!chiama[o.getTipo()]){
                possoChiamareCliente.await();
            }
            chiama[o.getTipo()] = false;
            operatoreLibero[o.getTipo()] = true;
            System.out.println("L'operatore "+o.getTipo()+" può chiamare un prossimo cliente ");
            possoRichiedereAssistenza.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        CallCenter cc = new CallCenterLC();
        cc.test(100);
    }
}
