package Squadra;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Squadra extends Thread {
    private Palazzo p;
    private final int tipo;
    private int pianoAttuale;
    public Squadra(Palazzo palazzo, int tipo, int pianoAttuale) {
        this.tipo = tipo;
        this.pianoAttuale = pianoAttuale;
        p = palazzo;
    }
    private Random random = new Random();

    public int getPianoAttuale() {
        return pianoAttuale;
    }

    public int getTipo() {
        return tipo;
    }


    public int generaProbabilita(){
        return random.nextInt((100-1)+1)+1;
    }

    @Override
    public void run() {
        try {
            while(p.pianoAttuale < p.numPiani){
                p.start(tipo);
                //TimeUnit.SECONDS.sleep(1);
                p.end(tipo);
            }
            System.out.println("La squadra di tipo "+tipo+" ha finito il suo lavoro");
        }catch (InterruptedException e){}
    }
}
