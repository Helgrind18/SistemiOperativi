package GalleriaDegliUffiziiii;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Guida extends Thread{
    private Galleria g;
    private final int lingua;
    public Guida(Galleria galleria, int i) {
        g = galleria;
        lingua = i;
    }
    private final int minAttesa = 2;
    private final int maxAttesa = 3;
    private Random random = new Random();
    @Override
    public void run() {
        try {
            while (true){
                g.attendiVisitatori(lingua);
                TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
                g.terminaVisita(lingua);
                System.out.println("Ora la guida "+lingua+" si riposa");
                TimeUnit.SECONDS.sleep(3);
            }
        }catch (InterruptedException e){}
    }
}
