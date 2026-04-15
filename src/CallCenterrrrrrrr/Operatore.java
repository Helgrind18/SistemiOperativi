package CallCenterrrrrrrr;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Operatore extends Thread{
    private CallCenter c;
    private int numero;
    public Operatore(CallCenter callCenter, int i) {
        c = callCenter;
        numero = i;
    }

    public int getNumero() {
        return numero;
    }
    private final int maxClienti = 15;
    private int clientiAttuali = 0;
    private final int minAttesa = 1;
    private final int maxAttesa = 10;
    private Random random = new Random();
    @Override
    public void run() {
        try {
            while (true){
                c.fornisciAssistenza();
                TimeUnit.MILLISECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
                c.prossimoCliente();
                clientiAttuali++;
                if(clientiAttuali == maxClienti){
                    System.out.println("Pausa caffè per "+numero);
                    TimeUnit.SECONDS.sleep(5);
                }
            }
        }catch (InterruptedException e){}
    }
}
