package CallCenterr;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread {
    private CallCenter cc;
    public Cliente(CallCenter callCenter) {
        cc = callCenter;
    }
    private Random random = new Random();
    private final int minAttesa = 1;
    private final int maxAttesa = 2;
    @Override
    public void run() {
        try {
            cc.richiediAssistenza(); // assistenza in Fifo
            TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+1)+minAttesa);
            cc.terminaChiamata();
        }catch (InterruptedException e){}
    }
}
