package TourFirenzee;

import java.util.LinkedList;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TourFirenzeLC extends TourFirenze {
    private Lock l = new ReentrantLock();
    private Condition devoAttendereGruppo = l.newCondition();
    private Condition inizioVisitaTurista = l.newCondition();
    private Condition fineVisitaTurista = l.newCondition();
    private final int maxPersone = 20;
    private LinkedList<Thread> codaFifo = new LinkedList<>();
    private boolean inGiro, permettiUscita, fineSpieazione;
    private int personeAttuali = 0;


    @Override
    protected void attendiFormazioneGruppo() throws InterruptedException {
        l.lock();
        try {
            while (inGiro || personeAttuali <= maxPersone) {
                System.out.println("La guida deve aspettare");
                devoAttendereGruppo.await();
            }
            System.out.println("La guida spiega il tour");
        } finally {
            l.unlock();
        }
    }

    @Override
    protected void visitaInizia() throws InterruptedException {
        l.lock();
        try {
            System.out.println("La guida inizia il tour");
            fineSpieazione = true;
            inGiro = true;
        } finally {
            l.unlock();
        }
    }

    @Override
    protected void visitaFine() throws InterruptedException {
        l.lock();
        try {
            System.out.println("La guida ha terminato la visita");
            permettiUscita = true;
            inGiro = false;
            fineSpieazione = false;
            fineVisitaTurista.signalAll();
        } finally {
            l.unlock();
        }
    }

    @Override
    protected void turistaInizia() throws InterruptedException {
        l.lock();
        try {
            codaFifo.addLast(Thread.currentThread());
            while (!possoIniziare()) {
                inizioVisitaTurista.await();
            }
            codaFifo.removeFirst();
            personeAttuali++;
            System.out.println("Entra un turista --> " + personeAttuali + " fineSpiegazione = " + fineSpieazione);
            if (personeAttuali >= maxPersone) {
                System.out.println("Ci sono tutti i turisti, allora segnalo alla guida di poter iniziare");
                devoAttendereGruppo.signal();
            }
            System.out.println("Continuo a far entrare le persone");
            inizioVisitaTurista.signalAll();

        } finally {
            l.unlock();
        }
    }

    private boolean possoIniziare() {
        return !inGiro && Thread.currentThread().equals(codaFifo.getFirst()) && !fineSpieazione;
    }

    @Override
    protected void turistaFine() throws InterruptedException {
        l.lock();
        try {
            while (!permettiUscita) {
                fineVisitaTurista.await();
            }
            personeAttuali--;
            System.out.println("Esce un turista");
            if (personeAttuali == 0) {
                System.out.println("Non ci sono più persone nella coda, allora sveglio quelli in attesa");
                permettiUscita = false;
                inizioVisitaTurista.signalAll();
            } else {
                fineVisitaTurista.signalAll();
            }
        } finally {
            l.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        TourFirenze tf = new TourFirenzeLC();
        tf.test();
    }
}
