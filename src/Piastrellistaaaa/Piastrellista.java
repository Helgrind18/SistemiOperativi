package Piastrellistaaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Piastrellista extends Thread{
    private Pavimento p;
    private int tipo;
    public Piastrellista(Pavimento pavimento, int i) {
        p = pavimento;
        tipo = i;
    }
    private int [] minAttesa = {4,2};
    private int [] maxAttesa = {6,3};
    private Random random = new Random();
    private int i = 0;
    private int j = 0;

    public void setI(int i) {
        this.i = i;
    }

    public void setJ(int j) {
        this.j = j;
    }

    public int getJ() {
        return j;
    }

    public int getI() {
        return i;
    }

    @Override
    public void run() {
        try {
            while(true){
                TimeUnit.SECONDS.sleep(1);
                String inizio = p.inizia(tipo);
                if(inizio == null){
                    System.out.println("Non esistono più lavori di tipo "+tipo);
                    return;
                }
                System.out.println("Inizio il lavoro di tipo "+tipo+" sul blocco "+inizio);
                attendi(tipo);
                p.finisci2(tipo,inizio);
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }

    private void attendi(int tipo) throws InterruptedException{
        TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa[tipo]-minAttesa[tipo]+1)+minAttesa[tipo]));
    }
}
