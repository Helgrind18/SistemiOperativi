package Cementificio;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private Cementificio c;
    public Cliente( Cementificio cementificio) {
        c = cementificio;
    }
    private Random random = new Random();
    private int sacchi;
    private final int minSacchi = 1;
    private final int maxSacchi = 3;
    @Override
    public void run() {
        try {
            sacchi = random.nextInt(maxSacchi-minSacchi+1)+minSacchi;
            c.entra();
            while (sacchi > 0){
                c.preleva();
                sacchi--;
                TimeUnit.SECONDS.sleep(1);
            }
            c.esci();
        }catch (InterruptedException e){}
    }
}
