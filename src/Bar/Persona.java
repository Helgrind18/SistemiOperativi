package Bar;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Persona extends Thread {
    private Bar b;
    private int[] minAttesa = {2, 3};
    private int[] maxAttesa = {4, 6}; //0 = pagare, 1 = bere

    public Persona(Bar bar) {
        b = bar;
    }

    @Override
    public void run() {
        try {
            int scelta = b.scegli();
            b.inizia(scelta);
           // attendi(scelta);
            b.finisci(scelta);
            System.out.println("=== Cambio attività ===");
            b.inizia(1 - scelta);
            //attendi(1 - scelta);
            b.finisci(1 - scelta);
            System.out.println("Una persona esce");
        } catch (InterruptedException e) {
        }
    }
    private Random random = new Random();

    private void attendi(int scelta) throws InterruptedException {
        TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa[scelta]-minAttesa[scelta]+1)+minAttesa[scelta]));
    }
}
