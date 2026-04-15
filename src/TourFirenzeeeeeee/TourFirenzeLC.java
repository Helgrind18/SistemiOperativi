package TourFirenzeeeeeee;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TourFirenzeLC extends TourFirenze {
    private Lock l = new ReentrantLock();
    private Condition attendo = l.newCondition();
    private Condition possoIniziareTurista = l.newCondition();
    private Condition possoIniziareVisita = l.newCondition();
    private Condition possoUscireTurista = l.newCondition();
    private List<Thread> attesaFifo = new LinkedList<>();
    private int personeAttuali = 0;
    private final int maxPersone = 20;
    private Random random = new Random();
    private final int minAttesa = 4;
    private final int maxAttesa = 5;
    private final int minPausa = 1;
    private final int maxPausa = 2;

    private boolean inTour;
    private boolean permessoUscita;
    @Override
    protected void attendiFormazioneGruppo() throws InterruptedException {
        l.lock();
        try {
            while(!possoIniziareTour()){
                attendo.await();
            }
            TimeUnit.SECONDS.sleep(2);
            System.out.println("La guida ha atteso la formazione del gruppo, ora inizia");
        }finally {
            l.unlock();
        }
    }

    private boolean possoIniziareTour() {
        return personeAttuali >= maxPersone && !inTour;
    }


    @Override
    protected void visitaInizia() throws InterruptedException{
        l.lock();
        try {
            inTour = true;
            System.out.println("La guida inizia la visita con "+personeAttuali);
            TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
            System.out.println("Fine parte 1");
            TimeUnit.SECONDS.sleep(random.nextInt(maxPausa-minPausa+1)+minPausa);
            System.out.println("Fine pausa");
            TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
            System.out.println("Fine parte 2");
        }finally {
            l.unlock();
        }
    }


    @Override
    protected void visitaFine() throws InterruptedException {
        l.lock();
        try {
            System.out.println("La guida ha terminato il tour, ora permette alle persone di uscire");
            permessoUscita = true;
            possoUscireTurista.signalAll();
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
                possoIniziareTurista.await();
            }
            attesaFifo.removeFirst();
            personeAttuali++;
            //System.out.println("Entra un turista");
            if(personeAttuali >= maxPersone){
                //System.out.println("Ci sono tutti, sveglio la guida");
                attendo.signal();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoEntrare() {
        return attesaFifo.getFirst().equals(Thread.currentThread()) && !inTour;
    }

    @Override
    protected void turistaFine() throws InterruptedException {
        l.lock();
        try {
            while(!permessoUscita){
                possoUscireTurista.await();
            }
            System.out.println("Esce un turista");
            personeAttuali--;
            if(personeAttuali == 0){
                System.out.println("Sono usciti tutti quanti, permetto ad altri di entrare");
                permessoUscita = false;
                inTour = false;
                possoIniziareTurista.signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        TourFirenze t = new TourFirenzeLC() ;
        t.test(60);
    }
}
