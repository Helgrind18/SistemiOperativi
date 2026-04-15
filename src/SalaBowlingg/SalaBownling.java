package SalaBowlingg;

public abstract class SalaBownling {
    public abstract String fornisciInformazioni() throws InterruptedException;
    public abstract void preparaPartita() throws InterruptedException;
    public abstract void gioca(String info) throws InterruptedException;
    public abstract void deposita() throws InterruptedException;
    protected final int maxTiri = 10;
    protected int k = 4;

    public void test() throws InterruptedException{
        Operatore o = new Operatore(this);
        o.setDaemon(true);
        o.start();
        for (int i = 0; i < k; i++) {
            Giocatore g = new Giocatore(this);
            g.start();
        }

    }
}
