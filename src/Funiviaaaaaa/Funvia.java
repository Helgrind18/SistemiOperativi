package Funiviaaaaaa;

public abstract class Funvia {
    protected abstract void pilotaStart() throws InterruptedException;

    protected abstract void pilotaEnd() throws InterruptedException;

    protected abstract void turistaSali(int t) throws InterruptedException;

    protected abstract void turistaScendi(int t) throws InterruptedException;

    protected void test(int piedi, int bici) {
        Pilota p = new Pilota(this);
        p.setDaemon(true);
        p.start();
        for (int i = 0; i < piedi; i++) {
            Turista t = new Turista(this,0);
            t.start();
        }
        for (int i = 0; i < bici; i++) {
            Turista t = new Turista(this,1);
            t.start();
        }
    }
}
