package GalleriaDegliUffiziiiiii;

import java.util.Random;

public class Guida extends Thread{
    private Galleria g;
    private int lingua;
    public Guida(Galleria galleria, int i) {
        g = galleria;
        lingua = i;
    }
    private Random random = new Random();
    @Override
    public void run() {
        try {
            while (true){
                g.attendiVisitatori(lingua);
               // TimeUnit.SECONDS.sleep(random.nextInt((5-3)+3)+1);
                g.terminaVisita(lingua);
             //   TimeUnit.SECONDS.sleep(3);
            }
        }catch (InterruptedException e ){}
    }
}
