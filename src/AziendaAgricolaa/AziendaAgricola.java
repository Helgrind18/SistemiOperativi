package AziendaAgricolaa;


public abstract class AziendaAgricola {
    protected int incasso = 0;
    protected final int numSacchiMax = 200;
    protected int numSacchiAttuali = numSacchiMax;
    protected Cliente [] clienti ;
    public abstract void paga(int numSacchi) throws InterruptedException;
    public abstract void ritira() throws InterruptedException;
    public abstract void carica() throws InterruptedException;

    public void test(int numclienti) throws InterruptedException {
        clienti = new Cliente[numclienti];
        for (int i = 0; i < numclienti; i++) {
            Cliente c = new Cliente (this);
            clienti[i] = c;
            c.start();
        }
        Magazziniere m = new Magazziniere(this);
        m.setDaemon(true);
        m.start();
        for (int i = 0; i < numclienti; i++) {
            clienti[i].join();
        }
        System.out.println("Incasso = "+incasso);
    }
}
