package Palazzo;

import java.util.concurrent.TimeUnit;

public class Squadra extends Thread{
    private Palazzo p;
    protected final int tipo;
    public Squadra(Palazzo palazzo, int i) {
        p = palazzo;
        tipo = i;
    }

    @Override
    public void run() {
        try {
            while (p.pianoAttuale < p.numPiani){
                p.start(tipo);
                TimeUnit.MILLISECONDS.sleep(1);
                p.end(tipo);
            }
            System.out.println("Non è più disponibile un lavoro di tipo "+tipo);
        }catch (InterruptedException e){}
    }
}
