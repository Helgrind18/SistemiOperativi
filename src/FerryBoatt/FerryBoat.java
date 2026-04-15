package FerryBoatt;

public abstract class FerryBoat {
    protected abstract void sali() throws InterruptedException;
    protected abstract void parcheggiatiEScendi() throws InterruptedException;
    protected abstract void imbarca() throws InterruptedException;
    protected abstract void terminaTraghettata() throws InterruptedException;

    protected final int maxAuto = 50;
    protected int autoAttuali = 0;

    protected void test(int numAutoVetture){
        Addetto a = new Addetto(this);
        a.setDaemon(true);
        a.start();
        for (int i = 0; i < numAutoVetture; i++) {
            Autovettura auto = new Autovettura(this);
            auto.start();
        }
    }
}
