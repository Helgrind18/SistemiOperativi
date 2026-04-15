package GalleriaDegliUffizii;

import java.sql.Time;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    private Galleria g;
    private int lingua;
    public Guida(Galleria  galleria, int lingua) {
        g = galleria;
        this.lingua = lingua;
    }

    public int getLingua() {
        return lingua;
    }

    private Random random = new Random();
    private final int minAttesa = 2;
    private final int maxAttesa = 3;

    @Override
    public void run() {
        try {
            while(true){
                g.attendiVisitatori(lingua);
                TimeUnit.SECONDS.sleep(5);
                System.out.println("La guida "+lingua+" inizia il giro ");
                TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
                g.terminaVisita(lingua);
                System.out.println("Ora la guida "+lingua+" si riposa ");
                TimeUnit.SECONDS.sleep(5);
            }
        }catch (InterruptedException e){}
    }
}
