package Cassaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private Cassa c;
    public Cliente(Cassa cassa) {
        c = cassa;
    }

    private int cassaAssociata;

    public int getCassaAssociata() {
        return cassaAssociata;
    }

    public void setCassaAssociata(int cassaAssociata) {
        this.cassaAssociata = cassaAssociata;
    }

    private Random random = new Random();
    private final int min = 1;
    private final int max = 20;
    @Override
    public void run() {
        try {
            int N = random.nextInt(max-min+1)+min;
            TimeUnit.MILLISECONDS.sleep(N);
            c.svuotaCarrello(N);
            c.paga(N);
        }catch (InterruptedException e){}
    }
}
