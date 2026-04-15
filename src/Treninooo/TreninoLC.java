package Treninooo;

import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TreninoLC extends Trenino{
    private Lock l = new ReentrantLock();
    private Condition possoSalire = l.newCondition();
    private Condition [] possoUscire = new Condition[numCabine];
    private Condition faccioScatto = l.newCondition();
    private Condition faccioSalire = l.newCondition();
    private Condition faccioScendere = l.newCondition();
    private int personeInAttesa = 0;
    private boolean permessoSalita;
    private boolean scatto;
    private int [] cabine = new int[numCabine];
    private int prossimaCabina;
    private boolean [] permessoDiscesa = new boolean[numCabine];

    public TreninoLC() {
        for (int i = 0; i < possoUscire.length; i++) {
            possoUscire[i] = l.newCondition();
        }
    }

    @Override
    protected void turSali() throws InterruptedException {
        l.lock();
        try {
            personeInAttesa++;
            while(!permessoSalita){
                possoSalire.await();
            }
            personeInAttesa--;
            cabine[prossimaCabina]++;
            System.out.println("Entra una persona nella cabina "+prossimaCabina);
            Turista t = (Turista)Thread.currentThread();
            t.setCabina(prossimaCabina);
            if(cabine[prossimaCabina] == numCabine){
                System.out.println("Ci sono tutti nella cabina "+prossimaCabina+". Effettuo uno scatto");
                scatto = true;
                faccioScatto.signal();
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void turScendi() throws InterruptedException {
        l.lock();
        try {
            Turista t = (Turista) Thread.currentThread();
            while(!permessoDiscesa[t.getCabinaAssociata()]){
                possoUscire[t.getCabinaAssociata()].await();
            }
            System.out.println("Esce una persona dalla cabina "+t.getCabinaAssociata());
            cabine[t.getCabinaAssociata()]--;
            if(cabine[t.getCabinaAssociata()] == 0){
                System.out.println("Sono usciti tutti dalla cabina "+t.getCabinaAssociata());
                permessoDiscesa[t.getCabinaAssociata()] = false;
                faccioSalire.signal();
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void impFaiScendere() throws InterruptedException {
        l.lock();
        try {
            if(cabine[prossimaCabina] == numCabine) {
                System.out.println("Faccio scendere la cabina "+prossimaCabina);
                permessoDiscesa[prossimaCabina] = true;
                possoUscire[prossimaCabina].signal();
                return;
            }
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void impFaiSalire() throws InterruptedException {
        l.lock();
        try {
            if(personeInAttesa >= numCabine){
                System.out.println("Ho davanti a me "+personeInAttesa+" persone, le faccio salire ");
                permessoSalita = true;
                possoSalire.signalAll();
                return;
            }
            System.out.println("Ho davanti a me "+personeInAttesa+" persone, eseguo uno scatto");
            scatto = true;
            faccioScatto.signal();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void impMuovi() throws InterruptedException {
        l.lock();
        try {
            while(!scatto){
                faccioScatto.await();
            }
            prossimaCabina = (prossimaCabina+1) % numCabine;
            System.out.println("Faccio uno scatto, la prossima cabina ad entrare / uscire sarà "+prossimaCabina);
            permessoDiscesa[prossimaCabina] = true;
            possoUscire[prossimaCabina].signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Trenino t = new TreninoLC();
        t.test(560);
    }
}
