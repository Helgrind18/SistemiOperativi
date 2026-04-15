package GalleriaDegliUffiziii;

public abstract class Galleria {
    protected abstract void iniziaVisita(int lingua) throws InterruptedException;

    protected abstract void esci(int lingua) throws InterruptedException;

    protected abstract void attendiVisitatori(int lingua) throws InterruptedException;

    protected abstract void terminaVisita(int lingua) throws InterruptedException;

    protected final int numGuide = 5;
    protected final int numVisitatori = 300;
    protected final int maxVisitatoriPerGuida = 30;

    protected void test(){
        for (int i = 0; i < numGuide; i++) {
            Guide g = new Guide(this,i);
            g.setDaemon(true);
            g.start();
        }
        for (int i = 0; i < numVisitatori; i++) {
            Visitatore v = new Visitatore(this);
            v.start();
        }
    }
}
