package Laghetto;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Addetto extends Thread{
    private Laghetto l;
    private int tipo;
    private Random random = new Random();
    private final int minRicarica = 300;
    private final int maxRicarica = 600;

    public Addetto(Laghetto laghetto, int i) {
        l = laghetto;
        tipo = i;
    }

    @Override
    public void run() {
        try {
            while(true){
                l.inizia(tipo);
                System.out.println("Addetto inizia a caricare i pesci");
                TimeUnit.MILLISECONDS.sleep(random.nextInt(maxRicarica-minRicarica+1)+minRicarica);
                l.finisci(tipo);
                System.out.println("Addetto ha finito di caricare i pesci ");
                TimeUnit.SECONDS.sleep(3);
            }
        }catch (InterruptedException e){}
    }
}
