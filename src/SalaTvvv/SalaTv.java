package SalaTvvv;

import java.util.Random;

public abstract class SalaTv {
    protected abstract void entra() throws InterruptedException;
    protected abstract void esce() throws InterruptedException;

    protected final int numCanali = 8;
    private final int min = 1;
    private Random random = new Random();
    protected void test(int numPersone){
        for (int i = 0; i < numPersone; i++) {
            Persona p = new Persona(this,random.nextInt(numCanali-min+1)+min);
            p.start();
        }
    }
}
