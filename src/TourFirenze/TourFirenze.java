package TourFirenze;

public abstract class TourFirenze {
    protected abstract void attendiFormazioneGruppo() throws InterruptedException;
    protected abstract void visitaInizia() throws InterruptedException;
    protected abstract void visitaFine() throws InterruptedException;
    protected abstract void turistaInizia() throws InterruptedException;
    protected abstract void turistaFine() throws InterruptedException;
    protected int turistiAttuali = 0;
    protected int maxTuristi = 20;
    protected void test(int numTuristi) throws InterruptedException{
        Guida g = new Guida (this);
        g.setDaemon(true);
        g.start();
        for (int i = 0; i < numTuristi; i++) {
            Turista t = new Turista(this);
            t.start();
        }
    }
}
