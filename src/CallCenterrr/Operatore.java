package CallCenterrr;

import java.util.concurrent.TimeUnit;

public class Operatore extends Thread{
    private CallCenter cc;
    private final int numOperatore ;
    public Operatore(CallCenter center, int i) {
        cc = center;
        numOperatore = i;
    }

    public int getNumOperatore() {
        return numOperatore;
    }

    private boolean libero = true;

    public boolean isLibero() {
        return libero;
    }

    public void setLibero(boolean libero) {
        this.libero = libero;
    }

    private int numClienti ;
    private final int maxClienti = 15;
    public int getNumClienti() {
        return numClienti;
    }

    public void setNumClienti(int numClienti) {
        this.numClienti = numClienti;
    }


    @Override
    public void run() {
        try {
            while(true){
                if(numClienti == maxClienti){
                    System.out.println("Pausa caffè");
                    TimeUnit.SECONDS.sleep(2);
                    numClienti = 0;
                }
                cc.fornisciAssistenza();
                cc.prossimoCliente();
                numClienti++;
            }
        }catch (InterruptedException e){}
    }
}
