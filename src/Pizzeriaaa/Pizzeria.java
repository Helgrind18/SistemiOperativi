package Pizzeriaaa;

public abstract class Pizzeria {
    public abstract void mangiaPizza() throws InterruptedException;
    public abstract void pizzaMangiata() throws InterruptedException;
    public abstract void preparaPizza() throws InterruptedException;
    public abstract void pizzaPronta() throws InterruptedException;
    protected final int maxPersone = 5;
    protected int personeAttuali = 0;
    public void test(int numClienti) throws InterruptedException{
        Pizzaiolo p = new Pizzaiolo(this);
        p.setDaemon(true);
        p.start();
        for (int i = 0; i < numClienti; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
    }
}
