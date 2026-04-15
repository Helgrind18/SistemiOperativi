package Funiviaa;

import java.util.LinkedList;

public abstract class Funivia {
    protected final int maxPostiFunivia = 6;
    protected int postiAttualiFunivia = 0;
    private LinkedList<Turista> turisti = new LinkedList<>();
    protected int numTurno = 0;
    public abstract void pilotaStart() throws InterruptedException;
    public abstract void pilotaEnd() throws InterruptedException;
    public abstract void turistaSali(int tipo) throws InterruptedException;
    public abstract void turistaScendi(int tipo) throws InterruptedException;

    public void test(int turistiAPiedi, int turistiInBici) throws InterruptedException {
        Pilota p = new Pilota(this);
        p.setDaemon(true);
        p.start();
        for (int i = 0; i < turistiAPiedi; i++) {
           Turista t = new Turista(this,0);
           turisti.addLast(t);
            t.start();
        }
        for (int i = 0; i < turistiInBici; i++) {
            Turista t = new Turista(this,1);
            turisti.addLast(t);
            t.start();
        }
        for(Turista t: turisti){
            t.join();
        }
    }

}
