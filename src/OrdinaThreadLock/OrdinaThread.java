package OrdinaThreadLock;

import java.util.ArrayList;
import java.util.Arrays;

public abstract class OrdinaThread {
    protected int numThread;
    protected int threadInEsecuzione = 0;
    protected int prossimaPosizioneThread = 0;
    protected ArrayList<ThreadOrdinato> ordine;
    public OrdinaThread(int numThread) {
        this.numThread = numThread;
        ordine = new ArrayList<>(numThread);
    }

    public abstract void posizionaThread(ThreadOrdinato current) throws InterruptedException;


    public void test(){
        for (int i = 0; i < numThread; i++) {
            ThreadOrdinato to = new ThreadOrdinato(this,i);
            to.start();
        }
    }

    @Override
    public String toString() {
        return ordine.toString();
    }

    public abstract void eseguiThread(ThreadOrdinato threadOrdinato) throws InterruptedException;
}
