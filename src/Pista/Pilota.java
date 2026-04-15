package Pista;

import javax.imageio.plugins.tiff.TIFFDirectory;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Pilota extends Thread{
    private Pista p;
    private int eta;
    private Random random = new Random();
    private int minAttesa = 1;
    private int maxAttesa = 2;
    public Pilota(Pista p, int eta){
        this.p = p;
        this.eta = eta;
    }
    private boolean haFinito = false;
    public int getEta() {
        return eta;
    }
    private int giri = 0;

    public int getGiri() {
        return giri;
    }

    public void setHaFinito(boolean haFinito) {
        this.haFinito = haFinito;
    }

    public boolean isHaFinito() {
        return haFinito;
    }

    @Override
    public void run() {
        try {
           p.noleggia();
            giri = p.entraInPista();
            System.out.println("Il pilota deve percorrere "+giri);
            while(giri > 0){
                System.out.println("Il pilota "+Thread.currentThread()+" fa un giro ");
                //TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+1)+minAttesa);
                giri--;
            }
            p.lasciaPista();
            p.riconsegna();
            System.out.println("Il pilota "+Thread.currentThread()+" esce dall'autodromo");
        }catch (InterruptedException e){}
    }
}
