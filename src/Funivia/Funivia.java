package Funivia;


import java.util.LinkedList;

public abstract class Funivia {

    protected final int TURISTA_A_PIEDI = 0;
    protected final int TURISTA_IN_BICI = 1;
    protected  int POSTI_FUNIVIA = 6;

    protected LinkedList<Thread> funivia = new LinkedList<>();

    public abstract void pilotaStart() throws InterruptedException;

    public abstract void pilotaEnd() throws InterruptedException;

    public abstract void turistaSali(int t) throws InterruptedException;

    public abstract void turistaScendi(int t) throws InterruptedException;

    public void test(int numTuristiPiedi, int numTuristiBici) {
        for (int i = 0; i < numTuristiPiedi; i++) {
            Turista t = new Turista(this, TURISTA_A_PIEDI,i);
            t.start();
        }

        for (int i = 0; i < numTuristiBici; i++) {
            Turista t = new Turista(this, TURISTA_IN_BICI,i+numTuristiPiedi);
            t.start();
        }
        Thread t = new Pilota(this);
        t.setDaemon(true);
        t.start();
    }

}
