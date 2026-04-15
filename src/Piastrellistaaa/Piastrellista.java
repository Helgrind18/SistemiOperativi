package Piastrellistaaa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Piastrellista extends Thread{
    private Pavimento p;
    private int tipo;
    private int i,j;
    public Piastrellista(Pavimento pavimento, int i) {
        p = pavimento;
        tipo = i;
    }
    private Random random = new Random();
    private int [] minAttesa = {4,2};
    private int [] maxAttesa = {6,3};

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
            while(true){
                TimeUnit.SECONDS.sleep(1); // il piastrellista prepara le attrezzature
                String inizio = p.inizia(tipo);
                if(inizio == null){
                    System.out.println("Non rimangono blocchi di tipo "+tipo);
                    return;
                }
                attendi();
                p.finisci(tipo,inizio);
                System.out.println("Il piastrellista ha finito e ora si riposa");
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }

    private void attendi() throws InterruptedException{
        int tempo = random.nextInt(maxAttesa[tipo]-minAttesa[tipo]+1)+minAttesa[tipo];
        TimeUnit.SECONDS.sleep(tempo);
    }
}
