package Piastrellistaaaaa;

import javax.swing.plaf.InsetsUIResource;
import java.util.concurrent.Semaphore;

public class PavimentoSem extends Pavimento{
    private Semaphore [][] colla = new Semaphore[Nrighe][Mcolonne];
    private Semaphore [][] piastrella = new Semaphore[Nrighe][Mcolonne];
    private Semaphore mutex = new Semaphore(1);
    private boolean [][] cellaDaIncollare = new boolean[Nrighe][Mcolonne];
    private boolean [][] piastrellaDaPosizionare = new boolean[Nrighe][Mcolonne];

    private int elementiCompletati = 0;
    public PavimentoSem() {
        for (int i = 0; i < Mcolonne; i++) {
            colla[0][i] = new Semaphore(1);
        }
        for (int i = 1; i < Nrighe; i++) {
            for (int j = 0; j < Mcolonne; j++) {
                colla[i][j] = new Semaphore(0);
            }
        }
        for (int i = 0; i < Nrighe; i++) {
            for (int j = 0; j < Mcolonne; j++) {
                piastrella[i][j] = new Semaphore(0);
            }
        }
    }

    @Override
    protected String inizia(int t) throws InterruptedException {
        Piastrellista curr = (Piastrellista) Thread.currentThread();
        String start = trovaLavoro(t,curr);
        if(start == null){
            return null;
        }
        int i = curr.getI();
        int j = curr.getJ();
        if(t == 0){
            colla[i][j].acquire();
        }
        else if(t == 1){
            piastrella[i][j].acquire();
        }
        return start;
    }

    private String trovaLavoro(int t,Piastrellista curr) throws InterruptedException{
        mutex.acquire();
        String start = null;
        if(t == 0){
            for (int i = 0; i < Nrighe; i++) {
                for (int j = 0; j < Mcolonne; j++) {
                    if(!cellaDaIncollare[i][j]){
                        cellaDaIncollare[i][j] = true;
                        curr.setI(i);
                        curr.setJ(j);
                        start = "B_"+i+"_"+j;
                        mutex.release();
                        return start;
                    }
                }
            }
        }
        if(t == 1){
            for (int i = 0; i < Nrighe; i++) {
                for (int j = 0; j < Mcolonne; j++) {
                    if(!piastrellaDaPosizionare[i][j]){
                        piastrellaDaPosizionare[i][j] = true;
                        curr.setI(i);
                        curr.setJ(j);
                        start = "B_"+i+"_"+j;
                        mutex.release();
                        return start;
                    }
                }
            }
        }
        mutex.release();
        System.out.println("Tutte le celle di tipo "+t+" sono occupate");
        return null;
    }

    @Override
    protected void finisci(int t, String b) throws InterruptedException {
        System.out.println("Ho finito il lavoro di tipo "+t+" sul blocco "+b);
        Piastrellista curr = (Piastrellista) Thread.currentThread();
        int i = curr.getI();
        int j = curr.getJ();
        if(t == 0){
            System.out.println("Ho posizionato la colla sul blocco, allora permetto il posizionamento della mattonella sul blocco "+b);
            piastrella[i][j].release();
        }
        else if(t == 1){
            System.out.println("Ho terminato anche il posizionamento della mattonella sul blocco "+b);
            mutex.acquire();
            elementiCompletati++;
            mutex.release();
            if(i < Nrighe-1 && elementiCompletati == Mcolonne){
                System.out.println("Siccome ancora ci sono dei blocchi da dover incollare, in quanto i = "+i+ " allora sblocco quello sopra di me");
                mutex.acquire();
                elementiCompletati = 0;
                mutex.release();
                svegliaRiga(i+1);
               // colla[i+1][j].release();
            }
            else {
                System.out.println("Ho posizionato il blocco sul blocco "+b+" non è necessario svegliare altri");
            }
        }
    }

    private void svegliaRiga(int i) {
        for (int j = 0; j < Mcolonne; j++) {
            colla[i][j].release();
        }
    }

    public static void main(String[] args) {
        Pavimento p = new PavimentoSem()    ;
        p.test(8,8);
    }
}
