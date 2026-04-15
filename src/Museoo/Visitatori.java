package Museoo;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Visitatori extends Thread{
    private Museo m;
    public Visitatori(Museo museo) {
        m = museo;
    }
    private final int minSA = 2;
    private final int maxSA = 4;
    private final int minSD = 2;
    private final int maxSD = 4;
    private Random random = new Random();
    @Override
    public void run() {
        try {
            //System.out.println(Thread.currentThread().getName()+" vuole entrare nella sala archeologica");
            m.visitaSA();
            //System.out.println(Thread.currentThread().getName()+" è entrato nella sala archeologica");
            TimeUnit.SECONDS.sleep(random.nextInt((maxSA-minSA)+1)+minSA);
            m.terminaVisitaSA();
            //System.out.println(Thread.currentThread().getName()+" vuole entrare nella sala dell'ermellino");
            m.visitaSD();
            //System.out.println(Thread.currentThread().getName()+" è entrato nella dell'ermellino");
            TimeUnit.SECONDS.sleep(random.nextInt((maxSD-minSD)+1)+minSD);
            m.terminaVisitaSD();
        }catch (InterruptedException e){}
    }
}
