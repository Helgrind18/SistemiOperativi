package GuidaTuristica;

import java.util.Arrays;

public abstract class TourFirenze {
    public abstract void attendiFormazioneGruppo() throws InterruptedException; // la guida attende la formazione del gruppo di turisti
    public abstract void visitaInizia() throws InterruptedException;
    public abstract void visitaFine() throws InterruptedException;
    public abstract void turistaInizia() throws InterruptedException;
    public abstract void turistaFine() throws InterruptedException;
    private Turista [] turistas = new Turista[40];
    protected final int maxPersone = 20;
    protected int personeAttuali = 0;

    public void test() throws InterruptedException{
        for (int i = 0; i < turistas.length; i++) {
            Turista t = new Turista(this);
            turistas[i] = t;
            t.start();
        }
        Guida g = new Guida(this);
        g.setDaemon(true);
        g.start();
        //System.out.println(Arrays.toString(turistas));
        for (int i = 0; i < turistas.length; i++) {
            turistas[i].join();
        }
        System.out.println("La guida ha finito le visite");
    }
}
