package TourFirenzeee;

import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    protected TourFirenze tf;
    public Guida(TourFirenze tourFirenze) {
        tf = tourFirenze;
    }

    @Override
    public void run() {
        try {
            while (true){
                tf.attendiFormazioneGruppo();
                tf.visitaInizia();
                tf.visitaFine();
                TimeUnit.SECONDS.sleep(2);
            }
        }catch (InterruptedException e){}
    }
}
