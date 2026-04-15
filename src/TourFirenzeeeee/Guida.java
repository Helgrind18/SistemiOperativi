package TourFirenzeeeee;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    private AgenziaTuristi ag;
    private int numPersone;
    public Guida(AgenziaTuristi agenziaTuristi, int numPersone) {
        ag = agenziaTuristi;
        this.numPersone = numPersone;
    }
    private Random random = new Random();
    @Override
    public void run() {
        try {
            while (numPersone != 0 ) {
                System.out.println("Attendo formazione del gruppo");
                ag.attendiFormazioneGruppo();
                TimeUnit.MILLISECONDS.sleep(15);
                System.out.println("Inizia il tour a piedi ");
                ag.visitaInizia();
                TimeUnit.MILLISECONDS.sleep(random.nextInt((50 - 40) + 40) + 1);
                System.out.println("Ora pausa ");
                TimeUnit.SECONDS.sleep(random.nextInt((2 - 1) + 1) + 1);
                System.out.println("Inizio seconda parte ");
                TimeUnit.MILLISECONDS.sleep(random.nextInt((50 - 40) + 40) + 1);
                ag.visitaFine();
                numPersone -= 5;
                TimeUnit.SECONDS.sleep(random.nextInt((2 - 1) + 1) + 1);
            }

        }catch (InterruptedException e){}    }
}
