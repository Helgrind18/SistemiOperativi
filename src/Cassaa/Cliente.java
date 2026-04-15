package Cassaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private Cassa c;
    private int prodotti;
    private Random r = new Random();
    private final int minVal = 1;
    private final int maxVal = 3;
    private int cassaAssociata = -1;

    public void setCassaAssociata(int cassaAssociata) {
        this.cassaAssociata = cassaAssociata;
    }

    public int getCassaAssociata() {
        return cassaAssociata;
    }

    public Cliente(Cassa cassa) {
        c = cassa;
        prodotti = r.nextInt((maxVal-minVal)+1)+minVal;
    }

    public int getProdotti() {
        return prodotti;
    }

    @Override
    public void run() {
        try {
            c.svuotaCarrello(prodotti);
            TimeUnit.SECONDS.sleep(1);
            c.paga(prodotti);
        }catch (InterruptedException e){}
    }
}
