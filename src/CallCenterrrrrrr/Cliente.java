package CallCenterrrrrrr;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread {
    private CallCenter cc;
    public Cliente(CallCenter callCenter) {
        cc = callCenter;
    }
    private int tipo;

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    private Random random = new Random();
    private final int minAttesa = 1;
    private final int maxAttesa = 2;
    @Override
    public void run() {
        try {
            cc.richiediAssistenza();

            TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);

            cc.terminaChiamata();
        }catch (InterruptedException e){}
    }
}
