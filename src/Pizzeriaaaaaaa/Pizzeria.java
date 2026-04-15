package Pizzeriaaaaaaa;

public abstract class Pizzeria {
    protected abstract void entra() throws InterruptedException;
    protected abstract void mangiaPizza() throws InterruptedException;
    protected abstract void preparaPizza() throws InterruptedException;
    protected abstract void serviPizza();

    protected void test(int numClienti){
        Pizzaiolo p = new Pizzaiolo(this);
        p.setDaemon(true);
        p.start();
        for (int i = 0; i < numClienti; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
    }
}
