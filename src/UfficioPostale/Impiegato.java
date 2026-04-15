package UfficioPostale;

import java.sql.Time;
import java.util.concurrent.TimeUnit;

public class Impiegato extends Thread{
    private UfficioPostale uf;
    private String op;
    private int i;
    private final int attesaA = 3;
    private final int attesaB = 5;
    private final int attesaC = 7;
    public Impiegato(UfficioPostale ufficioPostale, String c, int i) {
        uf = ufficioPostale;
        op = c;
        this.i = i;
    }

    @Override
    public void run() {
        try {
            while (true){
                //avrebbe avuto senso anche farlo ciclare finchè non fossero rimasi ticket disponibili per il suo codice, ma siccoem è demone, una volta che finiscono i suoi biglietti, tutti i thread clienti (non demoni) che arriveranno saranno subito interrotti (il loro run termina subito)
                uf.prossimoCliente(op);
                uf.eseguiOperazione(op);
                attendi();
            }
        }catch (InterruptedException e){}
    }
    public void attendi() throws InterruptedException{
        if(op.equals("A")){
            TimeUnit.MICROSECONDS.sleep(attesaA);
            return;
        }
        if(op.equals("B")){
            TimeUnit.MICROSECONDS.sleep(attesaB);
            return;
        }
        TimeUnit.MICROSECONDS.sleep(attesaC);
        return;
    }
}
