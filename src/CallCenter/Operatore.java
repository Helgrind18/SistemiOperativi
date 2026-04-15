package CallCenter;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Operatore extends Thread{
    private CallCenter c;
    private int minAttesa = 1;
    private int maxAttesa = 10;
    private Random random = new Random();
    private int personeServite = 0;
    private final int maxPersone = 15;
    private final int i;
    public Operatore(CallCenter callCenter, int i) {
        c = callCenter;
        this.i = i;
    }

    public int getI() {
        return i;
    }

    @Override
    public void run() {
        try {
            while (true){
                if(personeServite == maxPersone){
                    System.out.println("È COFFI BREC");
                    TimeUnit.SECONDS.sleep(5);
                    personeServite = 0;
                }
                c.fornisciAssistenza();
                personeServite++;
                TimeUnit.MILLISECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+minAttesa)+1);
                c.prossimoCliente();
            }
        }catch (InterruptedException e){}
    }
}
