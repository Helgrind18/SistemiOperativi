package TourFirenzee;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    private TourFirenze tf;
    public Guida(TourFirenze tourFirenze) {
        tf = tourFirenze;
    }
    private Random random = new Random();
    private final int minAttesaGiro = 4;
    private final int maxAttesaGiro = 5;
    private final int minAttesaPausa = 1;
    private final int maxAttesaPausa = 2;

    @Override
    public void run() {
        try {
            while(true){
                tf.attendiFormazioneGruppo();
                TimeUnit.SECONDS.sleep(8);
                tf.visitaInizia();
                int tempo = random.nextInt(maxAttesaGiro-minAttesaGiro+1)+minAttesaGiro;
                System.out.println("Prima parte che dura "+tempo);
                TimeUnit.SECONDS.sleep(tempo);
                tempo = random.nextInt(maxAttesaPausa-minAttesaPausa+1)+minAttesaPausa;
                System.out.println("Ora pausa che dura "+tempo);
                TimeUnit.SECONDS.sleep(tempo);
                tempo = random.nextInt(maxAttesaGiro-minAttesaGiro+1)+minAttesaGiro;
                System.out.println("Inizia la seconda parte che dura "+tempo);
                TimeUnit.SECONDS.sleep(tempo);
                tf.visitaFine();
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e ){}
    }
}
