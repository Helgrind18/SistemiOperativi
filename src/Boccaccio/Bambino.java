package Boccaccio;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Bambino extends Thread{
    private Boccaccio b;
    private final int colorePreferito;
    private Random random = new Random();
    public Bambino(Boccaccio boccaccio) {
        b = boccaccio;
        colorePreferito = random.nextInt(b.numColori);
    }

    public int getColorePreferito() {
        return colorePreferito;
    }

    public void setPiange(boolean piange) {
        this.piange = piange;
    }

    public boolean isPiange() {
        return piange;
    }

    private boolean piange;
    @Override
    public void run() {
        try {
            while(true){
                System.out.println("Il bambino prova a prendere la caramella di tipo "+colorePreferito+" da "+ Arrays.toString(b.caramelle));
                piange = b.prendi(colorePreferito);
                if(!piange){
                    b.piangi();
                    System.out.println("Il bambino non è riuscito a prendere le caramelle di tipo "+colorePreferito);
                }
                else {
                    System.out.println("Il bambino è riuscito a prendere la caramella "+colorePreferito+" ora la mangia --> "+ Arrays.toString(b.caramelle));
                    TimeUnit.SECONDS.sleep(random.nextInt((3-2+1)+2));
                }
                piange = true;

            }
        }catch (InterruptedException e){}
    }
}
