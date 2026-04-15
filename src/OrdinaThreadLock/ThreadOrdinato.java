package OrdinaThreadLock;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class ThreadOrdinato extends Thread {
    private OrdinaThread ordine;
    private int id;

    public ThreadOrdinato(OrdinaThread ordinaThread, int i) {
        ordine = ordinaThread;
        id = i;
    }

    @Override
    public void run() {
        try{
            //arriva un thread, dobbiamo eseguirlo in maniera ordinata
            ordine.posizionaThread(this); // prima lo posizioniamo, ovvero attendiamo che l'id attualmente in esecuzione sia quello del thread
            ordine.eseguiThread(this); // simuliamo l'esecuzione
        }catch (InterruptedException e){

        }
    }

    public int getIdThread() {
        return id;
    }
    @Override
    public String toString() {
        return "Thread "+id;
    }
}
