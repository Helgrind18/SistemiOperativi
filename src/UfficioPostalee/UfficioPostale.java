package UfficioPostalee;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public abstract class UfficioPostale {
    public abstract boolean ritiraTicket(String operazione) throws InterruptedException;
    public abstract void attendiSportello(String operazione) throws InterruptedException;
    public abstract void prossimoCliente() throws InterruptedException;
    public abstract void eseguiOperazione() throws InterruptedException;
    protected Map<String,Integer> ticketOperazione = new HashMap<>();
    protected String tipoOperazione = "ABC";
    private Cliente [] clienti;

    public void test(int numClienti) throws InterruptedException{
        for(int i = 0; i< tipoOperazione.length(); i++){
            ticketOperazione.put(""+tipoOperazione.charAt(i),50);
        }
        for (int i = 0; i < ticketOperazione.size(); i++) {
            Impiegato im = new Impiegato(this, ""+tipoOperazione.charAt(i));
            im.setDaemon(true);
            im.start();
        }
        clienti = new Cliente[numClienti];
        for (int i = 0; i < numClienti; i++) {
            String opCliente = ""+tipoOperazione.charAt(new Random().nextInt((tipoOperazione.length())));
           // System.out.println(opCliente);
            clienti[i] = new Cliente(this,opCliente);
            clienti[i].start();
        }
        for (int i = 0; i < numClienti; i++) {
            clienti[i].join();
        }
        System.out.println("La posta chiude");
    }
}
