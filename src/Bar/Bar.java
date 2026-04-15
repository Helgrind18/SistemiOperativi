package Bar;

public abstract class Bar {
    protected abstract int scegli() throws InterruptedException;
    protected abstract void inizia(int i) throws InterruptedException;
    protected abstract void finisci(int i) throws InterruptedException;
    protected int [] personeInFila = {0,0};
    protected final int maxPostiBancone = 4;
    protected int personeAlBancone = 0;
    protected void test(int numPersone) throws InterruptedException{
        for (int i = 0; i < numPersone; i++) {
            Persona p = new Persona(this);
            p.start();
        }
    }
}
