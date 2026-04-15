package GalleriaDegliUffizi;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Guida extends Thread {
    private Galleria g;
    private int lingua;
    public Guida(Galleria galleria, int i) {
        g = galleria;
        lingua = i;
    }

    @Override
    public void run() {
        try {
            while(true){
                g.attendiVisitatori(lingua); // attende che i visitatori si accodino
                TimeUnit.MILLISECONDS.sleep(20);
                TimeUnit.SECONDS.sleep(new Random().nextInt((3-2)+1)+2);
                g.terminaVisita(lingua);
                TimeUnit.SECONDS.sleep(2);
            }
        }catch (InterruptedException e ){}
    }
}
