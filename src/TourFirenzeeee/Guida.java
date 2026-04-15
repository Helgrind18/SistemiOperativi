package TourFirenzeeee;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    private TourFirenze t;
    public Guida(TourFirenze tourFirenze) {
        t = tourFirenze;
    }
    private Random random = new Random();

    @Override
    public void run() {
        try {
            while (true){
                System.out.println("La guida attende la formazione del gruppo");
                t.attendiFormazioneGruppo();
                System.out.println("La guida ha atteso, adesso spiega il tour");
                TimeUnit.SECONDS.sleep(2);
                System.out.println("La guida ha spiegato, adesso inizia il giro");
                t.visitaInizia();
                System.out.println("Prima parte");
                TimeUnit.SECONDS.sleep(2);
                System.out.println("Pausa");
                TimeUnit.SECONDS.sleep(1);
                System.out.println("Seconda parte");
                TimeUnit.SECONDS.sleep(2);
                System.out.println("La guida ha finito");
                t.visitaFine();
                System.out.println("Ora si riposa");
                TimeUnit.SECONDS.sleep(1);

            }
        }catch (InterruptedException e){}
    }
}
