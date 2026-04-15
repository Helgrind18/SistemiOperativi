package UfficioPostaleeeee;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.function.DoublePredicate;

public abstract class UfficioPostale {
    protected abstract boolean ritiraTicket(String operazione) throws InterruptedException;

    protected abstract void attendiSportello(String operazione) throws InterruptedException;

    protected abstract void prossimoCliente() throws InterruptedException;

    protected abstract void eseguiOperazione() throws InterruptedException;

    protected String operazione = "ABC";
    protected final int maxTicket = 50;
    protected Map<String,Integer> ticketOperazione = new HashMap<>();
    private Random random = new Random();

    public UfficioPostale() {
        for (int i = 0; i < operazione.length(); i++) {
            ticketOperazione.put(""+operazione.charAt(i),maxTicket);
        }
    }
    protected void test(int numClienti){
        for (int i = 0; i < operazione.length(); i++) {
            Impiegato im = new Impiegato(this,""+operazione.charAt(i));
            im.setDaemon(true);
            im.start();
        }
        for (int i = 0; i < numClienti; i++) {
            String o = ""+operazione.charAt(random.nextInt(operazione.length()));
            Cliente c = new Cliente(this,o);
            c.start();
        }
    }

}
