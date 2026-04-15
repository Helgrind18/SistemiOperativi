package GalleriaDegliUffiziii;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Guide extends Thread{
    private Galleria g;
    private int lingua;
    public Guide(Galleria galleria, int i) {
        g = galleria;
        lingua = i;
    }

    private Random random = new Random();
    private final int minAttesa = 2;
    private final int maxAttesa = 3;

    @Override
    public void run() {
        try {
            while(true){
                g.attendiVisitatori(lingua);
                TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa+1)+minAttesa));
                g.terminaVisita(lingua);
                System.out.println("La guida "+lingua+" ha terminato la visita, ora si riposa");
                TimeUnit.SECONDS.sleep(3);
            }
        }catch (InterruptedException e){}
    }
}
