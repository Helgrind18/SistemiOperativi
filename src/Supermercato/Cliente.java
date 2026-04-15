package Supermercato;

import java.util.Random;
import java.util.Timer;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private Cassa cassa;
    private int i;
    private int n;
    private Random rnd = new Random();
    public Cliente(Cassa cassa, int i) {
        this.cassa = cassa;
        this.i = i;

    }

    @Override
    public void run() {
        n = rnd.nextInt(20-1)+1; // il cliente sceglie N prodotti (N fra 1 e 20)
        //il cliente impiega 20*N secondi per scegliere i prodotti
        try {
            System.out.println("Il cliente "+i+" sta riempiendo il suo carrello con "+n+" prodotti, pagherà "+5*n+"€");
            TimeUnit.MILLISECONDS.sleep(20*n); // riempie il carrello
            cassa.svuotaCarrello(n);
            System.out.println("Il cliente "+i+" sta svuotando il carrello");
            cassa.paga(n);
            System.out.println("Il cliente "+i+" sta uscendo");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
