package GalleriaDegliUffizii;

import java.util.Random;

public class Visitatore extends Thread{
    private Galleria g;
    private final int lingua;
    private Random random = new Random();

    public Visitatore(Galleria galleria) {
        g = galleria;
        lingua = random.nextInt(g.guide);
    }

    public int getLingua() {
        return lingua;
    }

    @Override
    public void run() {
        try {
            g.iniziaVisita(lingua);
            g.esci(lingua);
        }catch (InterruptedException e){}
    }
}
