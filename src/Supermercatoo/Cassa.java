package Supermercatoo;

public abstract class Cassa {
    protected abstract void svuotaCarrello(int N) throws InterruptedException;

    protected abstract void scansiona() throws InterruptedException;

    protected abstract void paga(int N) throws InterruptedException;

    protected abstract void prossimoCliente() throws InterruptedException;

    protected void test(int numClienti){
        Cassiere c = new Cassiere(this);
        c.setDaemon(true);
        c.start();
        for (int i = 0; i < numClienti; i++) {
            Cliente cl = new Cliente(this);
            cl.start();
        }
    }
}
