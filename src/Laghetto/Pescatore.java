package Laghetto;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Pescatore extends Thread{
    private Laghetto l;
    private int tipo;
    private Random random = new Random();
    private final int minPesca = 200;
    private final int maxPesca = 800;
    public Pescatore(Laghetto laghetto, int i) {
        l = laghetto;
        tipo = i;
    }

    @Override
    public void run() {
        try {
            while(true){
                l.inizia(tipo);
                System.out.println("Pescatore pesca");
                TimeUnit.MILLISECONDS.sleep(random.nextInt(maxPesca-minPesca+1)+minPesca);
                l.finisci(tipo);
                System.out.println("Pescatore finisce di pescare");
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }
}
