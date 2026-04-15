package Pizzeriaa;

public abstract class Pizzeria {
    protected Cliente [] clienti;
    protected final int maxPersoneASedere = 5;
    protected int personeAttuali = 0;
    public abstract void entra() throws InterruptedException;
    public abstract void mangiaPizza() throws InterruptedException;
    public abstract void preparaPizza() throws InterruptedException;
    public abstract void serviPizza() throws InterruptedException;
    public void test(int numClienti) throws InterruptedException{
        Pizzaiolo p = new Pizzaiolo(this);
        p.setDaemon(true);
        p.start();
        clienti = new Cliente[numClienti];
        for (int i = 0; i < numClienti; i++) {
            clienti[i] = new Cliente(this);
            clienti[i].start();
        }
        for (int i = 0; i < numClienti; i++) {
            clienti[i].join();
        }

        System.out.println("Tutti i clienti sono andati via");
    }
}
