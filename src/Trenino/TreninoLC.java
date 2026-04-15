package Trenino;

import java.nio.charset.CoderResult;
import java.util.Enumeration;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TreninoLC extends Trenino {
    private Lock l = new ReentrantLock();
    private Condition possoSalire = l.newCondition();
    private Condition[] possoScendere = new Condition[numCabine];
    private Condition possoFarSalire = l.newCondition();
    private Condition possoMuovere = l.newCondition();
    private Condition possoFarScendere = l.newCondition();
    private boolean[] permessoUscita = new boolean[numCabine];
    private boolean permessoEntrata = false;
    private boolean permessoMovimento = false;

    public TreninoLC() {
        for (int i = 0; i < numCabine; i++) {
            permessoUscita[i] = false;
            possoScendere[i] = l.newCondition();
        }
    }

    @Override
    protected void turSali() throws InterruptedException {
        l.lock();
        try {
            personeInAttesa++;
            while (!possoSalire()) {
                possoSalire.await();
            }
            personeInAttesa--;
            cabine[index]++;
            System.out.println("Un turista sale, persone presenti nella cabina " + index + " = " + cabine[index]);
            if (cabine[index] == numCabine) {
                System.out.println("we rolling ");
                permessoEntrata = false;
                permessoMovimento = true;
                possoMuovere.signalAll();
                return;
            }
            possoSalire.signalAll();
        } finally {
            l.unlock();
        }
    }

    private boolean possoSalire() {
        return cabine[index] < numCabine && permessoEntrata;
    }

    @Override
    protected void turScendi() throws InterruptedException {
        l.lock();
        try {
            while (!possoScendere()) {
                possoScendere[index].await();
            }
            System.out.println("Esce una persona dalla cabina " + index + " => " + cabine[index]);
            cabine[index]--;
            if (cabine[index] == 0) {
                System.out.println("Non ci sono più persone per quella cabina, allora permetto di farne salire altre ");
                possoFarSalire.signal();
                return;
            }
            possoScendere[index].signalAll();
        } finally {
            l.unlock();
        }
    }

    private boolean possoScendere() {
        return permessoUscita[index];
    }

    @Override
    protected void impFaiScendere() throws InterruptedException {
        l.lock();
        try {
            System.out.println("Qui con "+index+" => "+cabine[index]);
            if (cabine[index] == 0) {
                System.out.println("Faccio salire la cabina numero " + index);
                permessoEntrata = true;
                permessoMovimento = false;
                possoFarSalire.signal();
                return;
            }
            while (!possoFarScendere()) {
                possoFarScendere.await();
            }
            System.out.println("Faccio scendere la cabina numero " + index);
            permessoUscita[index] = true;
            possoScendere[index].signalAll();
        } finally {
            l.unlock();
        }
    }

    private boolean possoFarScendere() {
        return cabine[index] == numCabine;
    }

    @Override
    protected void impFaiSalire() throws InterruptedException {
        l.lock();
        try {
            System.out.println("Qui con "+index);
            if (personeInAttesa < numCabine && cabine[index] != 0) {
                System.out.println("NON ci sono almeno 10 persone "+personeInAttesa);
                permessoMovimento = true;
                possoMuovere.signal();
            }
            while (!possoFarSalire()) {
                possoFarSalire.await();
            }
            System.out.println("Ci sono almeno 10 persone "+personeInAttesa);
            permessoMovimento = false;
            possoSalire.signalAll();
        } finally {
            l.unlock();
        }
    }

    private boolean possoFarSalire() {
        return personeInAttesa >= numCabine && permessoEntrata;
    }

    @Override
    protected void impMuovi() throws InterruptedException {
        l.lock();
        try {
            System.out.println("AAAA");
            while (!possoMuovere()) {
                possoMuovere.await();
            }
            index = (index + 1) % numCabine;
            System.out.println("Muovo di uno scatto, la prossima cabina a svuotarsi sarà " + index);
            possoFarScendere.signal();
        } finally {
            l.unlock();
        }
    }

    private boolean possoMuovere() {
        return permessoMovimento;
    }
    public static void main(String[] args) throws InterruptedException{
        Trenino t = new TreninoLC();
        t.test(150);
    }
}
