package Barr;

public abstract class Bar {
    protected abstract void ordinaCocktail(int tipo) throws InterruptedException;
    protected abstract void preparaCocktail() throws InterruptedException;
    protected abstract void beviEpaga(int tipo) throws InterruptedException;
    protected abstract void chiudiBar() throws InterruptedException;
    protected final int [] prezzi = {6,8};
    protected int incasso = 0;
    protected void test(int clienti) throws InterruptedException{
        Barman b = new Barman(this);
        b.setDaemon(true);
        b.start();
        for (int i = 0; i < clienti; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
        b.join();
        System.out.println("Incasso: "+incasso);
    }

}
