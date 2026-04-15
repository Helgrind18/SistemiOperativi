package Cementificio;

public abstract class Cementificio {
    protected abstract void entra() throws InterruptedException;
    protected abstract void esci();
    protected abstract void preleva() throws InterruptedException;
    protected abstract void iniziaRifornimento() throws InterruptedException;
    protected abstract void terminaRifornimento() throws InterruptedException;

    protected final int N = 10;
    protected final int P = 100;

    protected void test(int numClienti){
        Addetto a = new Addetto(this);
        a.setDaemon(true);
        a.start();
        for (int i = 0; i < numClienti; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
    }
}
