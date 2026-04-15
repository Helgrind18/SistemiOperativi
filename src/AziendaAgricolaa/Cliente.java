package AziendaAgricolaa;

import java.util.Random;
import java.util.Timer;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread {
    private AziendaAgricola a;
    public Cliente(AziendaAgricola aziendaAgricola) {
        a = aziendaAgricola;
    }

    private Random random = new Random();
    @Override
    public void run() {
        try {
            int sacchetti = random.nextInt((10-1)+1)+1;
            a.paga(sacchetti);
           // System.out.println("Cliente "+Thread.currentThread().getName()+" deve ritirare "+sacchetti);
            while (sacchetti > 0){
                sacchetti--;
                a.ritira();
                TimeUnit.SECONDS.sleep(1);
            }
         //   System.out.println("Il cliente "+Thread.currentThread().getName()+ " ha terminato di ritirare i sacchi");
        }catch (InterruptedException e){}

    }
}
