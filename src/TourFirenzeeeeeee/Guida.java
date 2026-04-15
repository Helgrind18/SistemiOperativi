package TourFirenzeeeeeee;

import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    private TourFirenze tf;
    public Guida(TourFirenze tf){
        this.tf = tf;
    }
    public void run(){
        try{
            while (true){
                tf.attendiFormazioneGruppo();
                tf.visitaInizia();
                tf.visitaFine();
                System.out.println("La guida ha terminato, ora si riposa");
                TimeUnit.SECONDS.sleep(1);
            }
        }catch(InterruptedException e){}
    }
}
