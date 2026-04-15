package SalaTV;

public abstract class SalaTV {
    protected abstract int sceglie();
    protected abstract void entra(int scelta) throws InterruptedException;
    protected abstract void guarda(int scelta) throws InterruptedException;
    protected abstract void esce(int scelta) throws InterruptedException;

    protected int canaleAttuale = -1;

    protected int maxPersone = 30;
    protected final int numCanali = 8;
    protected int [] guardaCanale = new int[numCanali];
    protected int [] voglioGuardareCanale = new int[numCanali];
    protected void test(int numPersone) throws InterruptedException{
        for (int i = 0; i < numPersone; i++) {
            Persona p = new Persona(this);
            p.start();
        }
    }
}
