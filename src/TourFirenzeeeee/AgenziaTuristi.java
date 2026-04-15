package TourFirenzeeeee;

public abstract class AgenziaTuristi {
    private int numPersone = 5;
    public abstract void attendiFormazioneGruppo() throws InterruptedException;
    public abstract void visitaInizia() throws InterruptedException;
    public abstract void turistaInizia() throws InterruptedException;
    public abstract void visitaFine() throws InterruptedException;
    public abstract void turistaFine() throws InterruptedException;

    public void test(int numTuristi){
        for (int i = 0; i < numTuristi; i++) {
            Turista t = new Turista(this);
            t.start();
        }
        Guida g = new Guida(this,numPersone);
        g.setDaemon(true);
        g.start();
    }
}
