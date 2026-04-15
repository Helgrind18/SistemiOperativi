package SalaTvv;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Persona extends Thread{
    private SalaTv s;
    public Persona(SalaTv salaTv) {
        s = salaTv;
    }
    private final int minAttesa = 3;
    private final int maxAttesa = 5;
    private Random random = new Random();
    private int canale;

    public int getCanale() {
        return canale;
    }

    public void run(){
        try {
            canale = s.scegli();
            s.entra();
            TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa-minAttesa+1)+minAttesa);
            s.esce();
        }catch (InterruptedException e){}
    }
}
