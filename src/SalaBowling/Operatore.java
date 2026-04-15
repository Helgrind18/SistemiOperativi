package SalaBowling;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Operatore extends Thread {
    private SalaBowling sb;
    private Random random = new Random();
    private final int minAttesa = 1;
    private final int maxAttesa = 3;
    public Operatore(SalaBowling salaBowling) {
        sb = salaBowling;
    }

    @Override
    public void run() {
        try {
            sb.preparaPartita();
            TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa+1)+minAttesa));
            sb.deposita();
        }catch (InterruptedException e){}
    }
}
