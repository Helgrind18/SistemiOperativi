package Funiviaaa;

public abstract class Funivia {
    public abstract void pilotaStart() throws InterruptedException;
    public abstract void pilotaEnd() throws InterruptedException;
    public abstract void turistaSali(int tipo) throws InterruptedException;
    public abstract void turistaScendi(int tipo) throws InterruptedException;
    protected final int tipi = 2;
    protected int [] numTuristiMax = new int[tipi];
    protected int [] numTuristiAttuali = new int[tipi];
    protected int piedi = 6;
    protected int turno = 0;
    protected int bici = 6;
    public Funivia(){
        numTuristiMax[0] = piedi;
        numTuristiMax[1] = bici;
    }
    public void test(int numTuristiPiedi,int numTuristiBici) throws InterruptedException{
        Pilota p = new Pilota(this);
        p.setDaemon(true);
        p.start();
        for (int i = 0; i < numTuristiPiedi; i++) {
            Turista t = new Turista(this,0);
            t.start();
        }
        for (int i = 0; i < numTuristiBici; i++) {
            Turista t = new Turista(this,1);
            t.start();
        }
    }
}
