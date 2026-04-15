package Funiviaaaa;

public abstract class Funivia {
    protected abstract void pilotaStart() throws InterruptedException;
    protected abstract void pilotaEnd() throws InterruptedException;
    protected abstract void turistaSali(int t) throws InterruptedException;
    protected abstract void turistaScendi(int t) throws InterruptedException;
    protected int tipi = 2;
    protected int [] personeAttuali = new int[tipi];
    protected int [] maxPersone = {6,3};
    protected void test(int numPiedi, int numBici) throws InterruptedException{
        Pilota p = new Pilota(this);
        p.setDaemon(true);
        p.start();
        for (int i = 0; i < numPiedi; i++) {
            Turista t = new Turista(this,0); // 0 = turista a piedi
            t.start();
        }
        for (int i = 0; i < numBici; i++) {
            Turista t = new Turista(this,1);
            t.start();
        }
    }
}
