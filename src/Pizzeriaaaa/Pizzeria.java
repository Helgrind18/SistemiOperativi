package Pizzeriaaaa;

public abstract class Pizzeria {
    protected abstract void entra() throws InterruptedException;
    protected abstract void mangiaPizza() throws InterruptedException;
    protected abstract void preparaPizza() throws InterruptedException;
    protected abstract void serviPizza() throws InterruptedException;
    protected final int maxPersone = 5;
    protected int personeAttuali = 0;
    protected int NTavoli = 3;
    protected int [] personeAttualiTavoli = new int [NTavoli];
    protected void test(int numClienti) throws InterruptedException{
        Pizzaiolo p = new Pizzaiolo(this);
        p.setDaemon(true);
        p.start();
        for (int i = 0; i < numClienti; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
    }
}
