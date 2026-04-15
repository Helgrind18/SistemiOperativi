package Pizzeriaaaaaa;

public abstract class Pizzeria {
    protected abstract void entra() throws InterruptedException;

    protected abstract void mangiaPizza() throws InterruptedException;

    protected abstract void preparaPizza() throws InterruptedException;

    protected abstract void serviPizza() throws InterruptedException;
    protected final int maxPersone = 5;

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
