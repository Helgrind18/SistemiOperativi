package Funiviaaaaa;

public abstract class Funivia {
    protected abstract void pilotaStart() throws InterruptedException;

    protected abstract void pilotaEnd() throws InterruptedException;

    protected abstract void turistaSali(int t) throws InterruptedException;

    protected abstract void turistaScendi(int t) throws InterruptedException;
    protected int aPiedi = 18;
    protected int inBici = 9;
    protected int turno = 0;
    protected int tipi= 2;
    protected void test(){
        Pilota p = new Pilota(this);
        p.setDaemon(true);
        p.start();
        for (int i = 0; i < aPiedi; i++) {
            Turista t = new Turista(this,0); // 0 = turista a piedi
            t.start();
        }
        for (int i = 0; i < inBici; i++) {
            Turista t = new Turista(this,1); // 1 = turista in bici
            t.start();
        }
    }
}
