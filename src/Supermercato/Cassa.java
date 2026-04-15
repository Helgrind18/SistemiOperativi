package Supermercato;

public abstract class Cassa {

    public abstract void svuotaCarrello(int N) throws InterruptedException;
    public abstract void scansiona() throws InterruptedException;
    public abstract void paga(int N) throws InterruptedException;
    public abstract void prossimoCliente() throws InterruptedException;

    public void test(int numeroClienti){
        Cassiere c = new Cassiere(this);
        c.setDaemon(true);
        c.start();
        for(int i=0; i<numeroClienti; i++) {
            Cliente cl = new Cliente(this, i);
            cl.start();
        }
    }
}
