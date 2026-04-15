package TreAule;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TreAuleLC extends TreAule {
    private Lock l = new ReentrantLock();
    private Condition possoIniziare = l.newCondition();
    private Condition possoChiamare = l.newCondition();
    private boolean chiamo = true;
    private List<Thread> codaFifo = new LinkedList<>();

    @Override
    protected void studenteInizia() throws InterruptedException {
        l.lock();
        try {
            codaFifo.addLast(Thread.currentThread());
            while (!possoIniziare()) {
                possoIniziare.await();
            }
            codaFifo.removeFirst();
            Studente s = (Studente) Thread.currentThread();
            assegnaAula(s);
            capienza[s.getAula()]--;
            System.out.println("Uno studente entra nell'aula " + s.getAula() + "--> " + Arrays.toString(capienza));
            if (trovaAula()) {
                chiamo = false;
                System.out.println("Aule piene");
            } else {
                possoChiamare.signal();
            }
        } finally {
            l.unlock();
        }
    }

    private boolean trovaAula() {
        int cnt = 0;
        for (int i = 0; i < capienza.length; i++) {
            if (capienza[i] == 0) {
                cnt++;
            }
        }
        return cnt == capienza.length;
    }


    private void assegnaAula(Studente s) {
        while (capienza[index] == 0) {
            index = (index + 1) % capienza.length;
        }
        s.setAula(index);
        index = (index + 1) % capienza.length;
        System.out.println("Prossimo indice --> " + index);
    }

    private boolean possoIniziare() {
        return codaFifo.getFirst().equals(Thread.currentThread()) && chiamo;
    }

    @Override
    protected void studenteFinisce() throws InterruptedException {
        l.lock();
        try {
            Studente s = (Studente) Thread.currentThread();
            System.out.println("Uno studente esce dall'aula " + s.getAula() + " --> " + Arrays.toString(capienza));
            capienza[s.getAula()]++;
            chiamo = true;
            possoChiamare.signal();
        } finally {
            l.unlock();
        }
    }

    @Override
    protected void docenteChiama() throws InterruptedException {
        l.lock();
        try {
            while (!chiamo) {
                possoChiamare.await();
            }
            chiamo = true;
            possoIniziare.signalAll();
        } finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        TreAule t = new TreAuleLC();
        t.test(200);
    }
}
