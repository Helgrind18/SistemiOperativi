package Piastrellistaaaaaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Piastrellista extends Thread{
    private Pavimento p;
    private final int tipo;
    public Piastrellista(Pavimento pavimento, int i) {
        p = pavimento;
        tipo = i;
    }

    public int getTipo() {
        return tipo;
    }
    private String start = null;
    private Random random = new Random();
    private final int [] minAttesa = {4,2};
    private final int [] maxAttesa = {6,3};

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
                TimeUnit.SECONDS.sleep(1);
                start = p.inizia(tipo);
                if(start == null){
                    System.out.println("Non esistono più lavori di tipo "+tipo);
                    return;
                }
                TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa[tipo]-minAttesa[tipo]+1)+minAttesa[tipo]);
                p.finisci(tipo,start);
            }
        }catch (InterruptedException e){}
    }
}
