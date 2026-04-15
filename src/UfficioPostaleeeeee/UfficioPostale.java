package UfficioPostaleeeeee;

import java.util.Random;

public abstract class UfficioPostale {
    protected abstract boolean ritiraTicket(String operazione) throws InterruptedException;

    protected abstract void attendiSportello(String operazione) throws InterruptedException;

    protected abstract void prossimoCliente() throws InterruptedException;

    protected abstract void eseguiOperazione() throws InterruptedException;

    protected String operazione = "ABC";
    protected final int maxTicket = 50;
    protected int [] ticketOperazione = new int[operazione.length()];

    public UfficioPostale() {
        for (int i = 0; i < ticketOperazione.length; i++) {
            ticketOperazione[i] = maxTicket;
        }
    }

    private Random random = new Random();
    protected void test(int numClienti){
        for (int i = 0; i < operazione.length(); i++) {
            Impiegato im = new Impiegato(this,""+operazione.charAt(i));
            im.setDaemon(true);
            im.start();
        }
        for (int i = 0; i < numClienti; i++) {
            String op = ""+operazione.charAt(random.nextInt(operazione.length()));
            Cliente c = new Cliente(this,op);
            c.start();
        }
    }
    protected int getIndex(String op){
        for (int i = 0; i < operazione.length(); i++) {
            if(op.equals(""+operazione.charAt(i))){
                return i;
            }
        }
        return -1;
    }
}
