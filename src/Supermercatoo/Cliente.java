package Supermercatoo;

import java.util.Random;

public class Cliente extends Thread{
    private Cassa c;
    public Cliente(Cassa cassa) {
        c = cassa;
    }
    private int N;
    private Random random = new Random();

    public int getN() {
        return N;
    }

    @Override
    public void run() {
        try {
            N = random.nextInt(21);
            c.svuotaCarrello(N);
            c.paga(N);
        }catch (InterruptedException e){}
    }
}
