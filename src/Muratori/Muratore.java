package Muratori;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Muratore extends Thread{
    private Casa c;
    private int tipo;
    public Muratore(Casa casa, int i) {
        c = casa;
        tipo = i;
    }

    private Random random = new Random();
    private final int [] attesa= {1,1};
    private int i,j;

    public int getI() {
        return i;
    }

    public void setI(int i) {
        this.i = i;
    }

    public int getJ() {
        return j;
    }

    public void setJ(int j) {
        this.j = j;
    }

    @Override
    public void run() {
        try {
            while (true){
                TimeUnit.SECONDS.sleep(attesa[tipo]);
                boolean start = c.inizia(tipo);
                if(!start){
                    System.out.println("Non sono più disponibili lavori di tipo "+tipo);
                    return;
                }
                TimeUnit.SECONDS.sleep(1);
                c.termina(tipo);
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }
}
