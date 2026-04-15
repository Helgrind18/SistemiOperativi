package UfficioPostale;

import java.util.Random;

public abstract class UfficioPostale {
    protected final int numeroFile = 3;
    protected final int numeroTicket = 50;
    protected final int [] ticketRimanenti = new int[numeroFile];
    public UfficioPostale() {
        for (int i = 0; i < numeroFile; i++) {
            ticketRimanenti[i] = numeroTicket;
        }
    }
    protected String operazioni = "ABC";
    protected Impiegato [] impiegati = new Impiegato[numeroFile];
    public abstract boolean ritiraTicket(String operazione)throws InterruptedException;
    public abstract void attendiSportello(String operazione)throws InterruptedException;
    public abstract void prossimoCliente(String operazione)throws InterruptedException;
    public abstract void eseguiOperazione(String operazione)throws InterruptedException;
    public void test(int numeroClienti) throws InterruptedException{
        for (int i = 0; i < numeroClienti; i++) {
            String operazione = ""+operazioni.charAt(new Random().nextInt(operazioni.length()));
            Cliente c = new Cliente(this,operazione);
            c.start();
        }
        for (int i = 0; i < numeroFile; i++) {
            impiegati[i]  = new Impiegato(this,""+operazioni.charAt(i), i);
            impiegati[i].setDaemon(true);
            impiegati[i].start();
        }

    }
}
