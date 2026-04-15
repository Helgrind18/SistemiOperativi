package CallCenterr;

import java.util.Arrays;

public abstract class CallCenter {
    public abstract void richiediAssistenza() throws InterruptedException;
    public abstract void fornisciAssistenza() throws InterruptedException;
    public abstract void terminaChiamata() throws InterruptedException;
    public abstract void prossimoCliente() throws InterruptedException;
    protected final int MOperatori = 20;
    protected final int maxClientiDaServire = 15;
    protected int [] clientiServiti = new int[MOperatori];
    public void test(int numClienti, int numOperatori) throws InterruptedException{
        for (int i = 0; i < numOperatori; i++) {
            Operatore o = new Operatore(this,i);
            o.setDaemon(true);
            o.start();
        }
        for (int i = 0; i < numClienti; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
    }
}
