package CallCenterrrrrrrr;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private CallCenter c;
    public Cliente(CallCenter callCenter) {
        c = callCenter;
    }

    private int operatoreAssociato;

    public int getOperatoreAssociato() {
        return operatoreAssociato;
    }

    public void setOperatoreAssociato(int operatoreAssociato) {
        this.operatoreAssociato = operatoreAssociato;
    }

    private Random random = new Random();
    private final int minAttesa = 2;
    private final int maxAttesa = 6;
    @Override
    public void run() {
        try {
            c.richiediAssistenza();
            TimeUnit.MILLISECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
            c.terminaChiamata();
        }catch (InterruptedException e){}
    }
}
