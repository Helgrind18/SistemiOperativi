package Museo;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Visitatore extends Thread{
    private Museo m;
    private Random random = new Random();
    private final int minAttesaSala = 2;
    private final int maxAttesaSala = 3;
    private final int minAttesaDama = 2;
    private final int maxAttesaDama = 3;
    public Visitatore(Museo m){
        this.m = m;
    }

    @Override
    public void run() {
        try{
            m.visitaSA();
            attendi(minAttesaSala,maxAttesaSala);
            m.terminaVisitaSA();
            m.visitaSD();
            attendi(minAttesaDama,maxAttesaDama);
            m.terminaSD();
        }catch (InterruptedException e){}
    }

    private void attendi(int min, int max) throws InterruptedException{
        TimeUnit.SECONDS.sleep(random.nextInt((max-min)+min)+1);
    }
}
