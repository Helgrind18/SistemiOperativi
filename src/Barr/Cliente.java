package Barr;

import java.util.Random;

public class Cliente extends Thread{
    private Bar b;
    public Cliente(Bar bar) {
        b = bar;
    }
    private Random random = new Random();
    @Override
    public void run() {
        try {
            int tipo = random.nextInt(2);
            b.ordinaCocktail(tipo);
            b.beviEpaga(tipo);
            System.out.println("Un cliente esce ");
        }catch (InterruptedException e){}
    }
}
