package GalleriaDegliUffiziii;

import java.util.Random;

public class Visitatore extends Thread{
    private Galleria g;
    public Visitatore(Galleria galleria) {
        g = galleria;
    }
    private Random random = new Random();
    private int lingua ;

    @Override
    public void run() {
        try {
            lingua = random.nextInt(5);
            g.iniziaVisita(lingua);
            g.esci(lingua);
        }catch (InterruptedException e) {}
    }
}
