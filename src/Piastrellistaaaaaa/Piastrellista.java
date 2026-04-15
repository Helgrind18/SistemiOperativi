package Piastrellistaaaaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Piastrellista extends Thread{
    private Pavimento p ;
    private final int tipo;
    public Piastrellista(Pavimento pavimento, int i) {
        p = pavimento;
        tipo = i;
    }

    public int getTipo() {
        return tipo;
    }
    private Random random = new Random();
    private int [] minAttesa = {2,3};
    private int [] maxAttesa = {4,5};
    private String inizio;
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

    public String getInizio() {
        return inizio;
    }

    @Override
    public void run() {
        try {
            while (true){
                System.out.println("Un piastrellista di tipo "+tipo+" prepapra gli attrezzi");
                attendi(tipo);
                inizio = p.inizia(tipo);
                if(inizio == null){
                    System.out.println("Non ci sono più lavori del tipo "+tipo);
                    return;
                }
                p.finisci(tipo);
                System.out.println("Un piastrellista ora si riposa");
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }

    private void attendi(int tipo) throws InterruptedException{
        TimeUnit.SECONDS.sleep(random.nextInt(maxAttesa[tipo]-minAttesa[tipo]+1)+minAttesa[tipo]);
    }
}
