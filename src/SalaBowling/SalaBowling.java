package SalaBowling;

import java.util.LinkedList;

public abstract class SalaBowling {
    protected String[] giocatori ;
    protected final int numLanciGiocatori = 10;
    public SalaBowling(int kGiocatori){
        giocatori = new String[kGiocatori];
        for (int i = 0; i < kGiocatori; i++) {
            giocatori[i] = " ";
        }
    }

    protected Giocatore [] gg = new Giocatore[4];

    public abstract String fornisciInformazioni() throws InterruptedException;
    public abstract void preparaPartita() throws InterruptedException;
    public abstract void gioca(String info) throws InterruptedException;
    public abstract void deposita() throws InterruptedException;

    public void test(int numGiocatori) throws InterruptedException {
        Operatore o = new Operatore(this);
        //o.setDaemon(true);
        o.start();
        for (int i = 0; i < numGiocatori; i++) {
            Giocatore g = new Giocatore(this, ""+i);
            gg[i] = g;
            g.start();
        }
        for (int i = 0; i < numGiocatori; i++) {
            gg[i].join();
        }
        o.join();
    }
}
