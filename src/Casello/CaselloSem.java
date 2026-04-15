package Casello;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class CaselloSem extends Casello{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore [] porta = new Semaphore[Nporte];
    private Random random = new Random();

    public CaselloSem() {
        for (int i = 0; i < porta.length; i++) {
            porta[i] = new Semaphore(1,true);
        }
    }

    @Override
    protected int scegliPorta() throws InterruptedException {
        return random.nextInt(porta.length);
    }

    @Override
    protected void paga() throws InterruptedException {
        Veicolo v = (Veicolo) Thread.currentThread();
        porta[v.getPorta()].acquire();
        mutex.acquire();
        System.out.println("Un veicolo paga "+v.getX()*tarrifa);
        incasso += v.getX()*tarrifa;
        mutex.release();
        porta[v.getPorta()].release();
    }

    public static void main(String[] args) throws InterruptedException{
        Casello c = new CaselloSem();
        c.test(50);
    }
}
