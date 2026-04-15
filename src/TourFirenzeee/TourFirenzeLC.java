package TourFirenzeee;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TourFirenzeLC extends TourFirenze{
    private Lock l = new ReentrantLock();
    private List<Thread> attesaFifo = new LinkedList<>();
    private Condition attendoFormazione = l.newCondition();
    private Condition possoEntrareGruppo = l.newCondition();
    private Condition possoUscireGruppo = l.newCondition();
    private boolean uscita, tour;
    private int personeAttuali = 0;
    private int maxPersone = 20;
    @Override
    protected void attendiFormazioneGruppo() throws InterruptedException {
        l.lock();
        try {
            while(!possoPartire()){
                attendoFormazione.await();
            }
            System.out.println("Il gruppo si è formato, la guida inizia");
            TimeUnit.SECONDS.sleep(3);
            System.out.println("Persone dentro = "+personeAttuali);
            tour = true;
        }finally {
            l.unlock();
        }
    }

    private boolean possoPartire() {
        return personeAttuali >= maxPersone;
    }


    private Random random = new Random();
    private final int minAttesa = 2;
    private final int maxAttesa = 3;
    @Override
    protected void visitaInizia() throws InterruptedException {
        l.lock();
        try {
            System.out.println("Parte uno");
            TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
            System.out.println("Pausa ");
            TimeUnit.SECONDS.sleep(1);
            System.out.println("Parte due");
            TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void visitaFine() {
        l.lock();
        try {
            System.out.println("La guida ha finito la visita, ora permette ai turisti di uscire");
            uscita = true;
            possoUscireGruppo.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void turistaInizia() throws InterruptedException {
        l.lock();
        try {
            attesaFifo.addLast(Thread.currentThread());
            while(!possoEntrare()){
                possoEntrareGruppo.await();
            }
            attesaFifo.removeFirst();
            personeAttuali++;
            //System.out.println(personeAttuali);
            if(personeAttuali >= maxPersone){
               // System.out.println("Ci siamo tutti, sblocco la guida");
                attendoFormazione.signal();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoEntrare() {
        return !tour && attesaFifo.getFirst().equals(Thread.currentThread());
    }

    @Override
    protected void turistaFine() throws InterruptedException {
        l.lock();
        try {
            while (!uscita){
                possoUscireGruppo.await();
            }
            personeAttuali--;
            if(personeAttuali == 0){
                System.out.println("Sono usciti tutti i turisti ");
                uscita = false;
                tour = false;
                possoEntrareGruppo.signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        TourFirenze tf = new TourFirenzeLC() ;
        tf.test(60);
    }
}
