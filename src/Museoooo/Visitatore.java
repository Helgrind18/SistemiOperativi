package Museoooo;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Visitatore extends Thread{
    private Museo m;
    public Visitatore(Museo museo) {
        m = museo;
    }
    private final int []minAttesa = {1,3};
    private final int [] maxAttesa = {2,4};
    private Random random = new Random();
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

    private void attendi(int i) throws InterruptedException{
        TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa[i]-minAttesa[i]+1)+minAttesa[i]);
    }
}
