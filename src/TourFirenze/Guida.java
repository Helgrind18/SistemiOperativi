package TourFirenze;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    private TourFirenze tf;
    public Guida(TourFirenze tourFirenze) {
        tf = tourFirenze;
    }



    @Override
    public void run() {
        try {
            while(true){
                tf.attendiFormazioneGruppo();
                System.out.println("Spiego il tour");
                TimeUnit.SECONDS.sleep(2);
                tf.visitaInizia();
                tf.visitaFine();
            }
        }catch (InterruptedException e){}
    }
}
