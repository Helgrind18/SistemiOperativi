package AziendaAgricola;

import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AziendaAgricolaLC extends AziendaAgricola{
    private Lock l = new ReentrantLock();
    private Condition possoPagare = l.newCondition();
    private Condition devoCaricare = l.newCondition();
    private Condition possoRitirare = l.newCondition();
    //devo gestire la politica FIFO
    LinkedList<Thread> cassa = new LinkedList<>();
    LinkedList<Thread> ritiro = new LinkedList<>();
    public AziendaAgricolaLC(int numeroSacchetti) {
        super(numeroSacchetti);
    }

    @Override
    public void paga(int numSacchi) throws InterruptedException {
        l.lock();
        try{
            //arriva un cliente, che deve fare? deve verificare se sia il suo turno per pagare o meno, in quanto devo gestire l'ordine FIFO
            cassa.addLast(Thread.currentThread());
            while(!turnoCorretto(Thread.currentThread())){
                System.out.println("Non è il turno di pagare di "+Thread.currentThread()+" perchè la coda è formata così "+cassa.toString());
                possoPagare.await();
            }
            //se sono qua significa che il cliente possa pagare
            System.out.println(" è il turno di pagare di "+Thread.currentThread()+" perchè la coda è formata così "+cassa.toString());
            cassa.removeFirst(); // rimuovo il primo in quando gestisco il FIFO
            incasso += 3*numSacchi;
            System.out.println("Il cliente "+Thread.currentThread()+" sta pagando");
            //TimeUnit.SECONDS.sleep(5);
            //il cliente ha finito di pagare
            System.out.println("Il cliente "+Thread.currentThread()+" ha finito di pagare");
            possoPagare.signalAll();
        }finally {
            l.unlock();
        }

    }

    private boolean turnoCorretto(Thread thread) {
        return cassa.getFirst().equals(thread);
    }

    @Override
    public void ritira() throws InterruptedException {
        l.lock();
        try {
            ritiro.addLast(Thread.currentThread());
            while (!riescoARitirare(Thread.currentThread())){
                System.out.println("Non è il turno di ritirare di "+Thread.currentThread()+" perchè la coda è formata così "+ritiro.toString()+" e ci sono "+numeroSacchettiInMagazzino);
                possoRitirare.await();
            }
            //se sono qua significa che sia il turno del thread e che ci siano sacchetti all'interno del magazzino
            System.out.println(" è il turno di ritirare di "+Thread.currentThread()+" perchè la coda è formata così "+ritiro.toString());
            System.out.println("Il cliente "+Thread.currentThread()+" sta ritirando ");
            ritiro.removeFirst();
            //TimeUnit.SECONDS.sleep(3);
            numeroSacchettiRitirati++;
            numeroSacchettiInMagazzino--;
            System.out.println("Il cliente "+Thread.currentThread()+" ha finito di ritirare, restano ancora "+numeroSacchettiInMagazzino);
            if (numeroSacchettiInMagazzino == 0){
                System.out.println("Il cliente "+Thread.currentThread()+" ha esaurito i sacchi in magazzino ");
                devoCaricare.signal();
            }
            possoRitirare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean riescoARitirare(Thread t) {
        return ritiro.getFirst().equals(t) && numeroSacchettiInMagazzino > 0;
    }

    @Override
    public void carica() throws InterruptedException {
        l.lock();
        try {
            while(!necessarioRiempire()){
                devoCaricare.await();
            }
            numeroSacchettiInMagazzino = numeroSacchettiIniziali;
            System.out.println("il magazziniere ha riempito il magazzino");
            possoRitirare.signalAll();
        }finally {
            l.unlock();
        }
    }

    private boolean necessarioRiempire() {
        return numeroSacchettiInMagazzino == 0;
    }

    public static void main(String[] args) throws InterruptedException {
        AziendaAgricola a = new AziendaAgricolaLC(200);
        a.test(100);
    }
}
