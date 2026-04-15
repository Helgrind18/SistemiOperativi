package CallCenterrrrrrrr;

public abstract class CallCenter {
    protected abstract void richiediAssistenza() throws InterruptedException;
    protected abstract void fornisciAssistenza() throws InterruptedException;
    protected abstract void terminaChiamata() throws InterruptedException;
    protected abstract void prossimoCliente() throws InterruptedException;

    protected final int operatori = 20;

    protected void test(int numOperatori, int numClienti){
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
