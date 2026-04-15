package Pizzeriaaaaa;

public abstract class Pizzeria {
    protected abstract void mangiaPizza() throws InterruptedException;

    protected abstract void pizzaMangiata() throws InterruptedException;

    protected abstract void preparaPizza() throws InterruptedException;

    protected abstract void pizzaPronta() throws InterruptedException;
    protected final int maxPersone = 5;
    protected  int personeAttuali = 0;
    protected void test(int numPersone){
        Pizzaiolo p = new Pizzaiolo(this);
        p.setDaemon(true);
        p.start();
        for (int i = 0; i < numPersone; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
    }
}
