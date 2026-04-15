package CallCenterrrr;

import java.util.HashSet;
import java.util.Set;

public abstract class CallCenter {
    protected abstract void richiediAssistenza() throws InterruptedException;
    protected abstract void fornisciAssistenza() throws InterruptedException;
    protected abstract void terminaChiamata() throws InterruptedException;

    protected abstract void prossimoCliente() throws InterruptedException;
    protected final int numOperatori = 20;
    protected Set<Operatore> setOperatore = new HashSet<>();

    protected void test(int numOperatori, int numClienti) throws InterruptedException{
        for (int i = 0; i < numOperatori; i++) {
            Operatore o = new Operatore(this,i);
            setOperatore.add(o);
            o.setDaemon(true);
            o.start();
        }
        for (int i = 0; i < numClienti; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
    }

}
