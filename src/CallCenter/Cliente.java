package CallCenter;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private CallCenter c;
    private Random random = new Random();
    private int minAttesa = 2;
    private int maxAttesa= 6;
    public Cliente(CallCenter callCenter) {
        c = callCenter;
    }

    @Override
    public void run() {
        try {
            c.richiediAssistenza();
            TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+minAttesa)+1);
            c.terminaChiamata();
        }catch (InterruptedException e){}
    }
}
