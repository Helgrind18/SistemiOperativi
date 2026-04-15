package Pizzeria;

public abstract class Pizzeria {
    public abstract void entra() throws InterruptedException;
    public abstract void mangiaPizza() throws InterruptedException;

    public abstract void preparaPizza() throws InterruptedException;
    public abstract void serviPizza() throws InterruptedException;

    public void test(int numClienti){
        for (int i = 0; i < numClienti; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
        Pizzaiolo p = new Pizzaiolo(this);
        p.setDaemon(true);
        p.start();
    }
}
