package SalaBowlingg;

import java.util.concurrent.TimeUnit;

public class Operatore extends Thread {
    private SalaBownling s;

    public Operatore(SalaBownling s) {
        this.s = s;
    }

    @Override
    public void run() {
        try {
            while (true) {
                s.preparaPartita();
                TimeUnit.SECONDS.sleep(3);
                s.deposita();
            }
        } catch (InterruptedException e) {
        }
    }
}
