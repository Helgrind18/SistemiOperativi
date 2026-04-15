package CallCenter;

public abstract class CallCenter {
    protected final int NOperatori = 20;
    protected final int MClienti = 50;
    protected Cliente [] clienti = new Cliente[MClienti];
    protected Operatore [] operatori = new Operatore[NOperatori];
    public abstract void richiediAssistenza() throws InterruptedException;
    public abstract void fornisciAssistenza() throws InterruptedException;
    public abstract void terminaChiamata() throws InterruptedException;
    public abstract void prossimoCliente() throws InterruptedException;

    public void test() throws InterruptedException{
        for (int i = 0; i < NOperatori; i++) {
            operatori[i] = new Operatore(this,i);
            operatori[i].start();
        }
        for (int i = 0; i < MClienti; i++) {
            clienti[i] = new Cliente(this);
            clienti[i].start();
        }
        for (int i = 0; i < MClienti; i++) {
            clienti[i].join();
        }
    }

}
