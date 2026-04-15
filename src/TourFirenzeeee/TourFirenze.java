package TourFirenzeeee;

public abstract class TourFirenze {
    protected abstract void attendiFormazioneGruppo() throws InterruptedException;

    protected abstract void visitaInizia() throws InterruptedException;

    protected abstract void visitaFine();

    protected abstract void turistaInizia() throws InterruptedException;

    protected abstract void turistaFine() throws InterruptedException;

    protected final int maxPersone = 20;

    protected void test(int numTuristi){
        Guida g = new Guida(this);
        g.setDaemon(true);
        g.start();
        for (int i = 0; i < numTuristi; i++) {
            Turista t = new Turista(this);
            t.start();
        }
    }
}
