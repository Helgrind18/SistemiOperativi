package SalaBowlingggg;

public abstract class SalaBowling {
    protected abstract String fornisciInformazioni() throws InterruptedException;
    protected abstract void preparaPartita() throws InterruptedException;
    protected abstract void gioca(String info) throws InterruptedException;
    protected abstract void deposita() throws InterruptedException;

    protected final int kAmici = 4;

    protected void test() throws InterruptedException{
        Operatore o = new Operatore(this);
        o.setDaemon(true);
        o.start();
        for (int i = 0; i < kAmici; i++) {
            Giocatore g = new Giocatore(this);
            g.start();
        }
        o.join();
    }
}
