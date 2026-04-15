package SalaBowling;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Giocatore extends Thread {
    private SalaBowling sb;
    private String nome;
    private Random random = new Random();
    private int numeroScarpeGiocatore = random.nextInt(47-35+1)+35;
    private int numLanci = 10;

    public void setNumLanci(int numLanci) {
        this.numLanci = numLanci;
    }

    public int getNumLanci() {
        return numLanci;
    }

    public Giocatore(SalaBowling salaBowling, String i) {
        sb = salaBowling;
        nome = i;
    }

    public int getNumeroScarpeGiocatore() {
        return numeroScarpeGiocatore;
    }

    public String getNome() {
        return nome;
    }
    @Override
    public void run() {
        try{
            String info = sb.fornisciInformazioni();
            //TimeUnit.SECONDS.sleep(random.nextInt((4-2+1)+2));
            while(numLanci > 0){
                sb.gioca(info);
            }
            //System.out.println("Il giocatore "+getNome()+" ha finito i lanci, allora va nella coda del ritiro. numLanci =  "+numLanci);
            return;
        }catch (InterruptedException e){}

    }


}
