package Boccaccio;

public abstract class Boccaccio {
    protected abstract boolean prendi(int c) throws InterruptedException;
    protected abstract void piangi() throws InterruptedException;
    protected abstract void riempi() throws InterruptedException;
    protected final int numColori = 3;
    protected int numCaramelle = 0;
    protected final int maxCaramelle = 100;
    protected int bambiniChePiangono = 0;
    protected int lowerBound = 3;
    protected int [] caramelle = new int[numColori];
    protected void test(int numBambini) throws InterruptedException{
        Addetto a = new Addetto(this);
        a.setDaemon(true);
        a.start();
        for (int i = 0; i < numBambini; i++) {
            Bambino b = new Bambino(this);
            b.start();
        }
    }
}
