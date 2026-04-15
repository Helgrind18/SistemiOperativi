package SalaTvv;

public abstract class SalaTv {
    protected abstract int scegli() throws InterruptedException;
    protected abstract void entra() throws InterruptedException;
    protected abstract void esce() throws InterruptedException;

    protected final int maxPersone = 30;
    protected final int numCanali = 8;
    protected int personeAttuali = 0;
    protected void test(int numPersone){
        for (int i = 0; i < numPersone; i++) {
            Persona p = new Persona(this);
            p.start();
        }
    }
}
