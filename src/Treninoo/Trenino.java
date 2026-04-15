package Treninoo;

public abstract class Trenino {
    protected abstract void turSali() throws InterruptedException;

    protected abstract void turScendi() throws InterruptedException;

    protected abstract void impFaiScendere() throws InterruptedException;

    protected abstract void impFaiSalire() throws InterruptedException;

    protected abstract void impMuovi() throws InterruptedException;

    protected final int numCabine = 10;
    protected final int maxPersonePerCabina = 10;
    protected void test() {
        Impiegato i = new Impiegato(this);
        i.setDaemon(true);
        i.start();

        while (true){
            Turista t = new Turista(this);
            t.start();
        }
    }
}
