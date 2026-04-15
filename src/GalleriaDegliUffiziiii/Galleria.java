package GalleriaDegliUffiziiii;

public abstract class Galleria {
    protected abstract void iniziaVisita(int lingua) throws InterruptedException;
    protected abstract void esci(int lingua) throws InterruptedException;
    protected abstract void attendiVisitatori(int lingua) throws InterruptedException;
    protected abstract void terminaVisita(int lingua) throws InterruptedException;

    protected final int numGuide = 5;
    protected final int maxVisitatori = 200;
    protected final int maxVisitatoriPerGuida = 30;
    protected int visitatori =0;
    protected int [] visitatoriAttuali = new int[numGuide];

    protected void test(int numVisitatori, int numGuide) {
        for (int i = 0; i < numGuide; i++) {
            Guida g = new Guida(this,i); // ad ogni guida associo un intero numerico da 0 a numGuide-1
            g.setDaemon(true);
            g.start();
        }
        for (int i = 0; i < numVisitatori; i++) {
            Visitatori v = new Visitatori(this);
            v.start();
        }
    }
}
