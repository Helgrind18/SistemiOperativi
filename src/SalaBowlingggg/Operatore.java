package SalaBowlingggg;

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
            s.preparaPartita();

            s.deposita();
            System.out.println("L'operatore ha riposto le scarpe di tutti");
        }catch (InterruptedException e){}
    }
}
