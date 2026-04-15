package OrdinaThreadLock;

import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class OrdinaThreadLC extends OrdinaThread{
    private Lock l = new ReentrantLock();
    Condition possoPosizionare = l.newCondition();
    Condition possoEseguire = l.newCondition();
    public OrdinaThreadLC(int numThread) {
        super(numThread);
    }

    @Override
    public void posizionaThread(ThreadOrdinato current) throws InterruptedException {
        l.lock();
        try {
            while (current.getIdThread() != prossimaPosizioneThread){
                System.out.println("Il "+current+" sta attendendo poichè è attualmente in esecuzione "+threadInEsecuzione);
                possoPosizionare.await();
            }
            //se sono qua significa che il thread "i - esimo" sia pronto per essere sistemato correttamente e pronto ad essere eseguito
            System.out.println("Il "+current+" deve essere posizionato, situazione corrente = "+super.toString());
            ordine.add(current.getIdThread(),current);
            prossimaPosizioneThread++;
            System.out.println("Ho posizionato il thread "+ current+" la situazione è questa: "+super.toString()+" la prossima posizione sarà: "+prossimaPosizioneThread);
            possoEseguire.signalAll();
        }finally {
            l.unlock();
        }
    }

    @Override
    public void eseguiThread(ThreadOrdinato current) throws InterruptedException {
        l.lock();
        try {
            while (current.getIdThread() != threadInEsecuzione){
                System.out.println("Il "+current+" sta attendendo poichè è attualmente in esecuzione "+threadInEsecuzione);
                possoEseguire.await();
            }
            //se sono qua significa che il thread "i - esimo" sia pronto per essere sistemato correttamente e pronto ad essere eseguito
            TimeUnit.SECONDS.sleep(new Random().nextInt(5));
            ordine.set(threadInEsecuzione, null);
            threadInEsecuzione++;
            System.out.println("Ho eseuito il thread "+ current+" in posizione"+threadInEsecuzione+" la situazione è questa: "+super.toString()+" il prossimo thread in esecuzione sarà "+threadInEsecuzione);
            possoPosizionare.signalAll();
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        OrdinaThread ot = new OrdinaThreadLC(10);
        ot.test();
    }


}
