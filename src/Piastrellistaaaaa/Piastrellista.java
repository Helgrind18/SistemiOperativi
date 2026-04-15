package Piastrellistaaaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Piastrellista extends Thread{
    private Pavimento p;
    private int tipo;
    public Piastrellista(Pavimento pavimento, int i) {
        p = pavimento;
        tipo = i;
    }

    private final int [] minAttesa = {4,2};
    private final int [] maxAttesa = {6,3};

    private Random random = new Random();

    private int i,j;

    public int getI() {
        return i;
    }

    public int getJ() {
        return j;
    }

    public void setI(int i) {
        this.i = i;
    }

    public void setJ(int j) {
        this.j = j;
    }

    @Override
    public void run() {
        try {
            while (true){
                TimeUnit.SECONDS.sleep(1);
                String inizio = p.inizia(tipo);
                if (inizio == null){
                    System.out.println("Sono finiti i lavori di tipo "+tipo);
                    return;
                }
                //System.out.println("Inizio un lavoro di tipo "+tipo+" sul blocco "+inizio);
                attendi(tipo);
                p.finisci(tipo,inizio);
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }

    private void attendi(int tipo) throws InterruptedException{
        int tempo = random.nextInt((maxAttesa[tipo]-minAttesa[tipo]+1)+minAttesa[tipo]);
        TimeUnit.SECONDS.sleep(tempo);
    }
}
