package UfficioPostaleeee;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public abstract class UfficioPostale {
    protected abstract boolean ritiraTicket(String operazione) throws InterruptedException;
    protected abstract void attendiSportello(String operazione) throws InterruptedException;
    protected abstract void prossimoCliente() throws InterruptedException;
    protected abstract void eseguiOperazione() throws InterruptedException;

    protected String operazione = "ABC";
    protected Map<String,Integer> macchinettaEsterno = new HashMap<>();
    protected int numClienti = 20;
    private Random random = new Random();
    private int maxBiglietti = 5;
    public UfficioPostale() {
        for (int i = 0; i < operazione.length(); i++) {
            macchinettaEsterno.put(""+operazione.charAt(i),maxBiglietti);
        }
    }

    protected void test() throws InterruptedException{
        for (int i = 0; i < operazione.length(); i++) {
            Impiegato im = new Impiegato(this,""+operazione.charAt(i));
            im.setDaemon(true);
            im.start();
        }
        for (int i = 0; i < numClienti; i++) {
            int index = random.nextInt(operazione.length());
            Cliente c = new Cliente(this,""+operazione.charAt(index));
            c.start();
        }
    }

}
