package CallCenterrrrr;

import java.util.*;

public abstract class CallCenter {
    protected abstract void richiediAssistenza() throws InterruptedException;
    protected abstract void fornisciAssistenza() throws InterruptedException;
    protected abstract void terminaChiamata() throws InterruptedException;
    protected abstract void prossimoCliente() throws InterruptedException;

    protected final int numClienti = 50;
    protected final int numOperatori = 20;

    protected Set<Operatore> oc = new HashSet<>();

    public CallCenter() {
        for (int i = 0; i < numOperatori; i++) {
            Operatore o = new Operatore(this,i);
            oc.add(o);
        }
    }

    protected void test() {
        for (Operatore o : oc) {
            o.setDaemon(true);
            o.start();
        }
        for (int i = 0; i < numClienti; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
    }
}
