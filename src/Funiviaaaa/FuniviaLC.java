package Funiviaaaa;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FuniviaLC extends Funivia{
    private Lock l = new ReentrantLock();
    private Condition faccioSalire = l.newCondition();
    private Condition faccioScendere = l.newCondition();
    private Condition [] saleTipo = new Condition[tipi];
    private Condition [] scendeTipo = new Condition[tipi];
    private int turno = 0;
    private List<Long> id = new LinkedList<>();
    private boolean permessoDiscesa, esceTurista;
    public FuniviaLC() {
        for (int i = 0; i < tipi; i++) {
            saleTipo[i] = l.newCondition();
            scendeTipo[i] = l.newCondition();
        }
    }

    @Override
    protected void pilotaStart() throws InterruptedException {
        l.lock();
        try {
            while(personeAttuali[turno] > 0){
                faccioSalire.await();
            }
            System.out.println("Il pilota è a valle, faccio salire le persone di tipo "+turno);
            saleTipo[turno].signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void pilotaEnd() throws InterruptedException {
        l.lock();
        try {
            while(!permessoDiscesa){
                faccioScendere.await();
            }
            permessoDiscesa = false;
            System.out.println("Sono arrivato in cima con questo gruppo "+id);
            esceTurista = true;
            scendeTipo[turno].signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    protected void turistaSali(int t) throws InterruptedException {
        l.lock();
        try {
            while(!possoSalire(t)){
                saleTipo[t].await();
            }
            personeAttuali[t]++;
            id.addLast(Thread.currentThread().threadId());
            System.out.println("Sale un turista di tipo "+t);
            if(personeAttuali[t] == maxPersone[t]){
                System.out.println("Ci sono tutti quanti, faccio salire la funivia");
                permessoDiscesa = true;
                faccioScendere.signal();
            }
            else {
                saleTipo[t].signalAll();
            }
        }finally {
            l.unlock();
        }
    }

    private boolean possoSalire(int t) {
        return t == turno && personeAttuali[t] < maxPersone[t];
    }

    @Override
    protected void turistaScendi(int t) throws InterruptedException {
        l.lock();
        try {
            while(!esceTurista){
                scendeTipo[t].await();
            }
            personeAttuali[t]--;
            System.out.println("Esce una persona di tipo "+t);
            if(personeAttuali[t] == 0){
                System.out.println("Il gruppo si è svuotato, permetto al pilota di scendere");
                esceTurista = false;
                id.clear();
                turno = 1-turno;
                faccioSalire.signal();
            }
            else {
                scendeTipo[t].signalAll();
            }
        }finally {
            l.unlock();
        }
    }
    public static void main(String[] args) throws InterruptedException{
        Funivia f = new FuniviaLC();
        f.test(18,9);
    }
}
