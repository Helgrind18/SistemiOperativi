package Museooo;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Visitatore extends Thread{
    private Museo m;
    public Visitatore(Museo m){
        this.m = m;
    }

    private int [] minAttesa = {2,5};
    private int [] maxAttesa = {4,8};

    @Override
    public void run() {
        try {
            m.visitaSA();
            attendi(0);
            m.terminaVisitaSA();
            m.visitaSD();
            attendi(1);
            m.terminaVisitaSD();
        }catch (InterruptedException e){}
    }

    private Random random = new Random();

    private void attendi(int i) throws InterruptedException{
        TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa[i]-minAttesa[i]+1)+minAttesa[i]));
    }
}
