package Piastrellista;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Piastrellista extends Thread{
    private Pavimento p;
    private int tipo;
    private int colonna;
    public Piastrellista(Pavimento pavimento, int i, int colonna) {
        p = pavimento;
        tipo = i;
        this.colonna = colonna;
    }

    private int righeCompletate = 0;

    public int getRigheCompletate() {
        return righeCompletate;
    }

    public void setRigheCompletate(int righeCompletate) {
        this.righeCompletate = righeCompletate;
    }

    public int getColonna() {
        return colonna;
    }

    @Override
    public void run() {
       try {
           while(true){
               System.out.println("Il piastrellista "+tipo+" prepara le attrezzature");
               TimeUnit.SECONDS.sleep(1);
               String inizio = p.inizia(tipo);
               if(inizio == null){
                   System.out.println("Non rimangono più blocchi da lavorare");
                   return;
               }
               if(tipo == 1){
                   TimeUnit.SECONDS.sleep(new Random().nextInt((3-2)+1)+1);
               }
               else {
                   TimeUnit.SECONDS.sleep(new Random().nextInt((6-4)+1)+4);
               }
               System.out.println("Il piastrellista ha finito il suo blocco");
               p.finisci(tipo,inizio);
               TimeUnit.SECONDS.sleep(1);
           }
       }catch (InterruptedException e){}
    }
}
