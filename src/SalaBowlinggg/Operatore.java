package SalaBowlinggg;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Operatore extends Thread{
    private SalaBowling s;
    public Operatore(SalaBowling salaBowling) {
         s = salaBowling;
    }

    @Override
    public void run() {
        try {
            while(true){
                s.preparaPartita();
                s.deposita();
            }
        }catch (InterruptedException e ){}
    }
}
