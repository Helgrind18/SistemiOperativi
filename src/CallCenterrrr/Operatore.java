package CallCenterrrr;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Operatore extends Thread{
    private CallCenter cc;
    private int numOperatore ;
    public Operatore(CallCenter callCenter, int i) {
        cc = callCenter;
        numOperatore = i;
    }

    public int getNumOperatore() {
        return numOperatore;
    }

    private int minAttesa = 1;
    private int maxAttesa = 10;
    private int numClientiServiti = 0;
    private final int maxClienti = 15;
    private Random random = new Random();
    @Override
    public void run() {
        try {
            while(true){
                if(numClientiServiti == maxClienti){
                    System.out.println("Pausa caffè per l'operatore "+numOperatore);
                    TimeUnit.SECONDS.sleep(5);
                    numClientiServiti = 0;
                }
                cc.fornisciAssistenza();
                TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
                System.out.println("L'operatore "+numOperatore+" ha fornito assistenza, ora attende che il cliente la applichi");
                cc.prossimoCliente();
                numClientiServiti++;
            }
        }catch (InterruptedException e){}
    }
}
