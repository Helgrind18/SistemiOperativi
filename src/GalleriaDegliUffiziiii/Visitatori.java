package GalleriaDegliUffiziiii;

import java.util.Random;

public class Visitatori extends Thread{
    private Galleria g;
    private Random random = new Random();
    private final int lingua;
    public Visitatori(Galleria galleria) {
        g = galleria;
        lingua = random.nextInt(g.numGuide);
    }

    @Override
    public void run() {
        try {
            g.iniziaVisita(lingua);
            g.esci(lingua);
        }catch (InterruptedException e){}
    }
}
