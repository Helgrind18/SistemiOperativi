package Funiviaaaaaa;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FuniviaLC extends Funvia{
    private Lock l = new ReentrantLock();
    private Condition possoPartire = l.newCondition();
    private boolean inViaggio;
    private Condition  possoSalire = l.newCondition();
    private Condition  possoScendere = l.newCondition();
    private Condition faccioScendere = l.newCondition();
    private int turno;
    private int [] personeDentro = new int[2];
    private int [] max = {6,3};
    private boolean salita,discesa;
    private List<Long> cabina = new LinkedList<>();
    @Override
    protected void pilotaStart() throws InterruptedException {
        l.lock();
        try {
            while(inViaggio){
                possoPartire.await();
            }
            System.out.println("Il pilota è a valle, attende che i turisti "+turno+" salgano");
            salita = false;
            possoSalire.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void pilotaEnd() throws InterruptedException {
        l.lock();
        try {
            while (!salita){
                faccioScendere.await();
            }
            inViaggio = true;
            discesa = true;
            System.out.println("Il pilota è in cima con loro --> "+cabina);
            System.out.println("Permette a loro di uscire");
            possoScendere.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void turistaSali(int t) throws InterruptedException {
        l.lock();
        try {
            while (!possoSalire(t)){
                possoSalire.await();
            }
            personeDentro[t]++;
            cabina.addLast(Thread.currentThread().threadId());
            if(personeDentro[t] == max[t]){
                System.out.println("Ci sono tutti, salgo");
                salita = true;
                faccioScendere.signal();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoSalire(int t) {
        return t == turno && personeDentro[t] < max[t] && !salita;
    }

    @Override
    protected void turistaScendi(int t) throws InterruptedException {
        l.lock();
        try {
            while (!discesa){
                possoScendere.await();
            }
            personeDentro[t]--;
            if(personeDentro[t] == 0){
                System.out.println("Sono usciti tutti, permetto ad altri di entrare");
                turno = 1-turno;
                inViaggio = false;
                discesa = false;
                cabina.clear();
                possoPartire.signal();
            }
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        Funvia f = new FuniviaLC();
        f.test(18,9);
    }
}
