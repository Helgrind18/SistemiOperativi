package TourFirenzee;

import java.util.concurrent.TimeUnit;

public abstract class TourFirenze {
    protected abstract void attendiFormazioneGruppo() throws InterruptedException;
    protected abstract void visitaInizia() throws InterruptedException;
    protected abstract void visitaFine() throws InterruptedException;
    protected abstract void turistaInizia() throws InterruptedException;
    protected abstract void turistaFine() throws InterruptedException;

    protected void test()throws InterruptedException{
        Guida g = new Guida(this);
        g.setDaemon(true);
        g.start();
        while(true){
            Turista t = new Turista(this);
            t.start();
            TimeUnit.SECONDS.sleep(1);
        }

    }
}
