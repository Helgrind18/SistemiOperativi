package GalleriaDegliUffizi;

import java.util.Arrays;
import java.util.Random;

public abstract class Galleria {
    public abstract void iniziaVisita(int lingua) throws InterruptedException;
    public abstract void esci(int lingua) throws InterruptedException;
    public abstract void attendiVisitatori(int lingua) throws InterruptedException;
    public abstract void terminaVisita(int lingua) throws InterruptedException;

    private Visitatore [] visitatores;

    protected int numGuide = 5;
    protected final int maxPersoneGalleria = 200;
    protected int maxPersonePerGuida = 30;
    protected int [] personePerGuida;
    protected int [] personeAttualiPerGuida;

    public void test(int numVisitatori, int numGuide) throws InterruptedException {
        visitatores = new Visitatore[numVisitatori];
        personeAttualiPerGuida = new int[numGuide];
        personePerGuida = new int[numGuide];
        this.numGuide = numGuide;
        for (int i = 0; i < numVisitatori; i++) {
            int lingua = new Random().nextInt(5);
            visitatores[i] = new Visitatore(this,lingua);
            personePerGuida[lingua]++;
            visitatores[i].start();
        }

        for (int i = 0; i < numGuide; i++) {
            Guida g = new Guida(this, i);
            g.setDaemon(true);
            g.start();
        }
        for (int i = 0; i < numVisitatori; i++) {
            visitatores[i].join();
        }
        System.out.println("Tutti i visitatori hanno finito");
    }
}
