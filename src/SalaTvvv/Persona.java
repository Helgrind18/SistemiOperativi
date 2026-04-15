package SalaTvvv;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Persona extends Thread{
    private SalaTv s;
    private final int canale;
    public Persona(SalaTv salaTv, int i) {
        s = salaTv;
        canale = i;
    }

    public int getCanale() {
        return canale;
    }

    private final int maxAttesa = 5;
    private final int minAttesa = 1;
    private Random random = new Random();
    @Override
    public void run() {
        try {
            s.entra();
            TimeUnit.MILLISECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
            s.esce();
        }catch (InterruptedException e){}
    }
}
