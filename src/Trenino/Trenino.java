package Trenino;

public abstract class Trenino {
    protected abstract void turSali() throws InterruptedException;
    protected abstract void turScendi() throws InterruptedException;
    protected abstract void impFaiScendere() throws InterruptedException;
    protected abstract void impFaiSalire() throws InterruptedException;
    protected abstract void impMuovi() throws InterruptedException;
    protected int index = 0; // prossimo indice della cabina ad essere servito
    protected final int numCabine = 10;
    protected int personeInAttesa = 0;
    protected int [] cabine = new int[numCabine];


    protected void test(int numTuristi) throws InterruptedException{
        Impiegato im = new Impiegato(this);
        im.setDaemon(true);
        im.start();
        for (int i = 0; i < numTuristi; i++) {
            Turista t = new Turista(this);
            t.start();
        }
    }
}
