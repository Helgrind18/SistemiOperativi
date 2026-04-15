package UfficioPostaleeee;

import java.sql.Time;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UfficioPostaleLC extends UfficioPostale{
    private Lock l = new ReentrantLock();
    private Condition possoRitirare = l.newCondition();
    private LinkedList<Thread> codaRitiri = new LinkedList<>();
    private Condition possoChiamareCliente = l.newCondition()   ;
    private Map<String,LinkedList<Thread>> codaChiamate = new HashMap<>();
    private Condition devoAttendere = l.newCondition();
    private Map<String,Boolean> operatoreLibero = new HashMap<>();
    private Map<String,Boolean> inServizio = new HashMap<>();

    private Condition possoEseguireOperazione = l.newCondition();

    public UfficioPostaleLC() {
        for (int i = 0; i < operazione.length(); i++) {
            operatoreLibero.put(""+operazione.charAt(i), true);
            inServizio.put(""+operazione.charAt(i), true);
            codaChiamate.put(""+operazione.charAt(i), new LinkedList<>());
        }
    }

    @Override
    protected boolean ritiraTicket(String operazione) throws InterruptedException {
        l.lock();
        try {
            codaRitiri.addLast(Thread.currentThread());
            while(!possoRitirare()){
                possoRitirare.await();
            }
           // System.out.println("Il cliente "+Thread.currentThread().getName()+" vuole ritirare un ticket per l'operazione "+operazione);
            codaRitiri.removeFirst();
            macchinettaEsterno.put(operazione,macchinettaEsterno.get(operazione)-1);
            if(macchinettaEsterno.get(operazione) == 0){
                return false;
            }
            //System.out.println("Si mette in coda per la sua fila");
            LinkedList<Thread> coda = codaChiamate.get(operazione);
            coda.addLast(Thread.currentThread());
            codaChiamate.put(operazione,coda);
            devoAttendere.signalAll();
            possoRitirare.signalAll();
            return true;
        }finally {
            l.unlock();
        }
    }

    private boolean possoRitirare() {
        return codaRitiri.getFirst().equals(Thread.currentThread()) ;
    }

    @Override
    protected void attendiSportello(String operazione) throws InterruptedException {
        l.lock();
        try {
            while(!possoEssereServito(operazione)){
                devoAttendere.await();
            }
            System.out.println("Il cliente "+Thread.currentThread().getName()+" può finalmente essere servito ");
            LinkedList<Thread> coda = codaChiamate.get(operazione);
            coda.removeFirst();
            inServizio.put(operazione,true);
            operatoreLibero.put(operazione,false);
            codaChiamate.put(operazione,coda);
            possoEseguireOperazione.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoEssereServito(String operazione) {
        return  codaChiamate.get(operazione).getFirst().equals(Thread.currentThread()) && !inServizio.get(operazione) ;
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        l.lock();
        try {
            while(!possoChiamareCliente()){
                possoChiamareCliente.await();
            }
            Impiegato im = (Impiegato) Thread.currentThread();
            inServizio.put(im.getTipo(),false);
            devoAttendere.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean possoChiamareCliente() {
        Impiegato im = (Impiegato) Thread.currentThread();
        return operatoreLibero.get(im.getTipo());
    }

    @Override
    protected void eseguiOperazione() throws InterruptedException {
        l.lock();
        try {
            Impiegato im = (Impiegato) Thread.currentThread();
            while(!possoEseguireOperazione(im)){
                possoEseguireOperazione.await();
            }
            operatoreLibero.put(im.getTipo(),true);
            attendi(im.getTipo());
            System.out.println("Esce un cliente");
        }finally {
            l.unlock();
        }
    }

    private void attendi(String tipo) throws InterruptedException{
        if(tipo.equals("A")){
            TimeUnit.SECONDS.sleep(1);
        }
        if(tipo.equals("B")){
            TimeUnit.SECONDS.sleep(2);
        }
        if(tipo.equals("C")){
            TimeUnit.SECONDS.sleep(3);
        }
    }

    private boolean possoEseguireOperazione(Impiegato im) {
        return inServizio.get(im.getTipo());
    }

    public static void main(String[] args) throws InterruptedException{
        UfficioPostale uf = new UfficioPostaleLC();
        uf.test();
    }
}
