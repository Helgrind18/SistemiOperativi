package UfficioPostaleee;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;

public abstract class UfficioPostale {
    protected abstract boolean ritiraTicket(String operazione) throws InterruptedException;
    protected abstract void attendiSportello(String operazione) throws InterruptedException;
    protected abstract void prossimoCliente() throws InterruptedException;
    protected abstract void eseguiOperazione() throws InterruptedException;
    protected Map<String,Integer> operazioneTicket = new HashMap<>(); // questa mappa serve a gestire quanti ticket per quell'operazione la macchina possa fornire
    protected String operazione = "ABC";
    protected final int maxOperazioni = 50;
    protected Map<String, LinkedList<Thread>> code = new HashMap<>(); // questa mappa serve a gestire le code davanti allo sportello dell'impiegato dell'operazione "operazione"
    
    public UfficioPostale(){
        for (int i = 0; i < operazione.length(); i++) {
            operazioneTicket.put(""+operazione.charAt(i),maxOperazioni);
            code.put(""+operazione.charAt(i), new LinkedList<Thread>());
            System.out.println(code);
        }
        
    }
    
    protected void test(int numClienti, int numImpiegati) throws InterruptedException{
        for (int i = 0; i < numClienti; i++) {
            String operazioneCliente = ""+operazione.charAt(new Random().nextInt(operazione.length()));
            Cliente c = new Cliente(this,operazioneCliente);
            c.start();
        }
        for (int j = 0; j < numImpiegati; j++) {
            Impiegato im = new Impiegato(this,""+operazione.charAt(j));
            im.setDaemon(true);
            im.start();
        }
    }
}
