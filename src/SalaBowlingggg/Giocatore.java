package SalaBowlingggg;

import java.util.concurrent.TimeUnit;

public class Giocatore extends Thread{
    private SalaBowling s;
    private int numLanci = 10;
    private final int maxLanci = 10;
    public Giocatore(SalaBowling salaBowling) {
        s = salaBowling;
    }

    @Override
    public void run() {
        try {
            String info = s.fornisciInformazioni();
            while(numLanci > 0){
                s.gioca(info);
                TimeUnit.SECONDS.sleep(2); // simulo il lancio
                numLanci--;
            }
            System.out.println("Il giocatore "+info+" ha terminato i lanci");
        }catch (InterruptedException e ){}
    }
}
