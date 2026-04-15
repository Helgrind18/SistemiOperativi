package GuidaTuristica;

import javax.management.InstanceNotFoundException;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    private TourFirenze tf;
    private int minAttesaGiro = 4;
    private int maxAttesaGiro = 5;
    private int minAttesaPausa = 1;
    private int maxAttesaPausa = 2;

    private Random random = new Random();
    public Guida(TourFirenze tourFirenze) {
        this.tf = tourFirenze;
    }

    @Override
    public void run() {
        try {

            while (true) {
                System.out.println("La guida attende la formazione del gruppo");
                tf.attendiFormazioneGruppo();
                System.out.println("Il gruppo si è formato, inizio il tour a piedi ");
                tf.visitaInizia();
               // TimeUnit.SECONDS.sleep(random.nextInt((maxAttesaGiro-minAttesaGiro)+1)+minAttesaGiro);
                System.out.println("Fine prima parte");
              //  TimeUnit.SECONDS.sleep(random.nextInt((maxAttesaPausa-minAttesaPausa)+1)+minAttesaPausa);
                System.out.println("Inizio seconda parte ");
              //  TimeUnit.SECONDS.sleep(random.nextInt((maxAttesaGiro-minAttesaGiro)+1)+minAttesaGiro);
                tf.visitaFine();
                System.out.println("La guida si riposa");
                TimeUnit.SECONDS.sleep(1);

            }
        }catch (InterruptedException e){}
    }

}
