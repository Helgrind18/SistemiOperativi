package CacciaAlTesoro;

public abstract class CacciaAlTesoro {
    protected abstract boolean iniziaRicerca(int x,int y) throws InterruptedException;
    protected abstract boolean terminaRicerca(int x, int y) throws InterruptedException;
    protected final int N = 50;
    protected final int M = 70;
    protected final int X = 7;
    protected final int Y = 32;
    protected void test(int numCercatori) throws InterruptedException{
        for (int i = 0; i < numCercatori; i++) {
            Cercatore c = new Cercatore(this);
            c.start();
        }
    }
}
