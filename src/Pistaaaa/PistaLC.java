package Pistaaaa;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class PistaLC extends Pista {
    private Lock l = new ReentrantLock();
    private Condition possoNoleggiare = l.newCondition();
    private Condition possoEntrarePista = l.newCondition();
    private List<Pilota> codaS = new LinkedList<>();
    private List<Pilota> codaL = new LinkedList<>();
    private List<Thread> entrataInPista = new LinkedList<>();

    @Override
    protected void noleggia() throws InterruptedException {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            if (p.getEta() < 18) {
                codaS.addLast(p);
            } else {
                codaL.addLast(p);
            }
            while (!possoNoleggiare(p)) {
                possoNoleggiare.await();
            }
            System.out.println("Noleggia un pilota di età " + p.getEta());
            if (p.getEta() >= 18) {
                Lattuali--;
                codaL.removeFirst();

            }
            if (p.getEta() < 18) {
                Sattuali--;
                codaS.removeFirst();

            }
            possoEntrarePista.signalAll();
            possoNoleggiare.signalAll();
        } finally {
            l.unlock();
        }
    }

    private boolean possoNoleggiare(Pilota p) {
        if (p.getEta() < 18) {
            if (Sattuali > 0 && codaS.getFirst().equals(p)) {
                return true;
            }
            return false;
        }
        if (p.getEta() >= 18) {
            if (Lattuali > 0 && codaL.getFirst().equals(p)) {
                //System.out.println("POSSO NOLEGGIARE");
                return true;
            }
            return false;
        }
        return false;
    }


    private Random random = new Random();
    private final int minGiri = 3;
    private final int maxGiri = 5;

    @Override
    protected int entraInPista() throws InterruptedException {
        l.lock();
        try {
            entrataInPista.addLast(Thread.currentThread());
            while (!possoEntrareInPista()) {
                possoEntrarePista.await();
            }
            entrataInPista.removeFirst();
            kartAttuali++;
            return random.nextInt(maxGiri - minGiri + 1) + minGiri;
        } finally {
            l.unlock();
        }
    }

    private boolean possoEntrareInPista() {
        if (kartAttuali < M && entrataInPista.getFirst().equals(Thread.currentThread())) {
            //System.out.println("Posso entrare ");
            return true;
        }
        return false;
    }


    @Override
    protected void lasciaPista() throws InterruptedException {
        l.lock();
        try {
            System.out.println("Un pilota esce dalla pista");
            kartAttuali--;
            possoEntrarePista.signalAll();
        } finally {
            l.unlock();
        }
    }

    @Override
    protected void riconsegna() {
        l.lock();
        try {
            Pilota p = (Pilota) Thread.currentThread();
            System.out.println("Un pilota riconsegna il kart " + p.getEta());
            if (p.getEta() < 18) {
                Sattuali++;
            }
            if (p.getEta() >= 18) {
                Lattuali++;
            }
            possoNoleggiare.signalAll();
        } finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Pista p = new PistaLC();
        p.test(5, 15);
    }
}
