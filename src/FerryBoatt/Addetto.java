package FerryBoatt;

import java.util.concurrent.TimeUnit;

public class Addetto extends Thread {
    private FerryBoat fb;

    public Addetto(FerryBoat ferryBoat) {
        fb = ferryBoat;
    }

    @Override
    public void run() {
        try {
            while (true) {
                fb.imbarca();
                TimeUnit.SECONDS.sleep(5);
                System.out.println("Traghettata finita");
                fb.terminaTraghettata();
                TimeUnit.SECONDS.sleep(5);
            }
        } catch (InterruptedException e) {
        }
    }
}
