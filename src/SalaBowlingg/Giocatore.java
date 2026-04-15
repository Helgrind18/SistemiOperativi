package SalaBowlingg;

import java.util.concurrent.TimeUnit;

public class Giocatore extends Thread{
    private SalaBownling s;
    private int numTiri = 0;
    public Giocatore(SalaBownling s){
        this.s = s;
    }

    public int getNumTiri() {
        return numTiri;
    }

    public void setNumTiri(int numTiri) {
        this.numTiri = numTiri;
    }

    @Override
    public void run() {
        try {
            String info = s.fornisciInformazioni();
            while(numTiri != s.maxTiri){
                s.gioca(info);
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }
}
