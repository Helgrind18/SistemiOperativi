package CallCenterrrrr;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread {
    private CallCenter c;

    public Cliente(CallCenter callCenter) {
        c = callCenter;
    }

    private int numOperatore;

    public void setNumOperatore(int numOperatore) {
        this.numOperatore = numOperatore;
    }

    public int getNumOperatore() {
        return numOperatore;
    }
    Random random = new Random();
    @Override
    public void run() {

        try {
            c.richiediAssistenza();
            TimeUnit.SECONDS.sleep(random.nextInt(10-1+1)+1);
            c.terminaChiamata();
        } catch (InterruptedException e) {
        }
    }
}
