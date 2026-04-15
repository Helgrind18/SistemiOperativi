package CallCenterrr;

import java.util.HashMap;
import java.util.Map;

public abstract class CallCenter {
    protected abstract void richiediAssistenza() throws InterruptedException;
    protected abstract void fornisciAssistenza() throws InterruptedException;
    protected abstract void terminaChiamata() throws InterruptedException;
    protected abstract void prossimoCliente() throws InterruptedException;

    protected final int N = 20;
    protected int M = 50;

    protected Map<Operatore,Thread> OT = new HashMap<>();

    public CallCenter() {
        for (int i = 0; i < N; i++) {
            Operatore o = new Operatore(this,i);
            OT.put(o,null);
        }
    }

    protected void test(){
        for(Operatore o: OT.keySet()){
            o.setDaemon(true);
            o.start();
        }
        for (int i = 0; i < M; i++) {
            Cliente c = new Cliente(this);
            c.start();
        }
    }

}
