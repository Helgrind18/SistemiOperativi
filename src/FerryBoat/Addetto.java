package FerryBoat;

import java.util.concurrent.TimeUnit;

public class Addetto extends Thread {
    private FerryBoat ferryBoat;

    public Addetto(FerryBoat ferryBoat) {
        this.ferryBoat = ferryBoat;
    }

    @Override
    public void run() {
        try {

            while (ferryBoat.personeAttuali != ferryBoat.capienzaMassima) {
                ferryBoat.imbarca();
                TimeUnit.SECONDS.sleep(1);
                ferryBoat.personeAttuali++;
            }
            System.out.println("Inizia il viaggio ");
            TimeUnit.SECONDS.sleep(2);
            ferryBoat.terminaTraghettata();

        } catch (InterruptedException e) {
        }
    }
}
