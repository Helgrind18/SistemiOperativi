package CallCenterrrrrrr;

import javax.naming.directory.AttributeInUseException;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Operatore extends Thread {
    private CallCenter cc;
    private int tipo;
    public Operatore(CallCenter callCenter, int i) {
        cc = callCenter;
        tipo = i;
    }

    public int getTipo() {
        return tipo;
    }
    private int numClienti = 0;
    private int maxClienti = 10;
    private final int minAttesa = 1;
    private final int maxAttesa = 2;
    private Random random = new Random();

    @Override
    public void run() {
        try {
            while (true) {
                cc.fornisciAssistenza();
                TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
                cc.prossimoCliente();
                numClienti++;
                System.out.println("Clienti serviti per "+ tipo+" --> "+numClienti);
                if(numClienti == maxClienti){
                    numClienti = 0;
                    System.out.println("Pausa caffè per "+tipo);
                    TimeUnit.SECONDS.sleep(5);
                }
            }
        }catch (InterruptedException e){}
    }
}
