package SaltoConLastaaa;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

public abstract class Salto {
    protected abstract void inizio(Saltatore s) throws InterruptedException;

    protected abstract int arrivo(Saltatore s) throws InterruptedException;

    protected abstract boolean successivo() throws InterruptedException;

    protected Map<Saltatore,Float> classifica = new TreeMap<>(new Comparator<Saltatore>() {
        @Override
        public int compare(Saltatore o1, Saltatore o2) {
            if(o1.getAltezza() > o2.getAltezza()){
                return -1;
            }
            if(o1.getAltezza() == o2.getAltezza()){
                return 0;
            }
            return 1;
        }
    });

    protected void test(int numSaltatori) throws InterruptedException{
        Guidice g = new Guidice(this);
        g.setDaemon(true);
        g.start();
        for (int i = 0; i < numSaltatori; i++) {
            Saltatore s = new Saltatore(this,i);
            s.start();
            TimeUnit.MILLISECONDS.sleep(1);
        }
        g.join();
    }
}
