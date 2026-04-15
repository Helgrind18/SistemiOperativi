package Piastrellistaaa;

import java.util.Arrays;
import java.util.concurrent.Semaphore;

public class PavimentoSem extends Pavimento {
    private boolean[][] colla = new boolean[righe][colonne]; // se una cella è false allora non ho ancora piazzato la colla su quella cella
    private boolean[][] piastrella = new boolean[righe][colonne]; // se una cella è false allora non ho ancora piazzato la piastrella su quella cella
    private Semaphore mutex = new Semaphore(1);
    private Semaphore trovoCella = new Semaphore(1);
    private Semaphore[][] possoIncollare = new Semaphore[righe][colonne];
    private Semaphore[][] possoPosare = new Semaphore[righe][colonne];

    public PavimentoSem() {
        for (int i = 0; i < colonne; i++) {
            possoIncollare[0][i] = new Semaphore(2);
        }
        for (int i = 1; i < righe; i++) {
            for (int j = 0; j < colonne; j++) {
                possoIncollare[i][j] = new Semaphore(0);
            }
        }
        for (int i = 0; i < righe; i++) {
            for (int j = 0; j < colonne; j++) {
                possoPosare[i][j] = new Semaphore(0);
            }
        }
    }

    @Override
    protected String inizia(int t) throws InterruptedException {
        mutex.acquire();
        trovaCella(t);
        mutex.release();
        Piastrellista p = (Piastrellista) Thread.currentThread();
        if (p.getI() == -1) {
            return null;
        }
        if (t == 0) {
            possoIncollare[p.getI()][p.getJ()].acquire(2);
            System.out.println("Il piastrellista inizia ad incollare sul blocco (" + p.getI() + ";" + p.getJ() + ")");
            stampaMatrice(t);
        } else {
            possoPosare[p.getI()][p.getJ()].acquire();
            System.out.println("Il piastrellista inizia a posare sul blocco (" + p.getI() + ";" + p.getJ() + ")");
            stampaMatrice(t);
        }
        return "B_" + p.getI() + "_" + p.getJ();
    }
    private void stampaMatrice(int t) {
        if(t == 0){
            for (int i = 0; i < righe; i++) {
                for (int j = 0; j < colonne; j++) {
                    System.out.print(colla[i][j]+" ");
                }
                System.out.println();
            }
        }
        else {
            for (int i = 0; i < righe; i++) {
                for (int j = 0; j < colonne; j++) {
                    System.out.print(piastrella[i][j]+" ");
                }
                System.out.println();
            }
        }
    }
    private void trovaCella(int t) throws InterruptedException {
        trovoCella.acquire();
        Piastrellista p = (Piastrellista) Thread.currentThread();
        boolean trovato = false;
        if (t == 0) {
            System.out.println("Cerco una piastrella da incollare ");
            stampaMatrice(t);
            for (int i = 0; i < righe; i++) {
                System.out.println("Analizzo la riga "+i+" -> "+ Arrays.toString(colla[i]));
                for (int j = 0; j < colonne; j++) {
                    if(!colla[i][j]){
                        p.setI(i);
                        p.setJ(j);
                        trovato = true;
                        System.out.println("L'ho trovata "+p.getI()+" "+p.getJ());
                        colla[p.getI()][p.getJ()] = true;
                        trovoCella.release();
                        return;
                    }
                }
            }
            p.setI(-1);
            trovoCella.release();
        }
        else {
            System.out.println("Cerco una piastrella da posare");
            stampaMatrice(t);
            for (int i = 0; i < righe; i++) {
                System.out.println("Analizzo la riga "+i+" -> "+ Arrays.toString(piastrella[i]));
                for (int j = 0; j < colonne; j++) {
                    if(!piastrella[i][j]){
                        p.setI(i);
                        p.setJ(j);
                        trovato = true;
                        System.out.println("L'ho trovata in piastrelle "+p.getI()+" "+p.getJ());
                        piastrella[p.getI()][p.getJ()] = true;
                        trovoCella.release();
                        return;
                    }
                }
            }
            p.setI(-1);
            trovoCella.release();
        }


    }

    @Override
    protected void finisci(int t, String B) throws InterruptedException {
        Piastrellista p = (Piastrellista) Thread.currentThread();
        if (t == 0) {
            System.out.println("Il piastrellista ha finito di incollare sul blocco (" + p.getI() + ";" + p.getJ() + ") ora lascia il posto alla mattonella");
            possoPosare[p.getI()][p.getJ()].release();
        } else {
            System.out.println("Il piastrellista ha finito di posare sul blocco (" + p.getI() + ";" + p.getJ() + ") ora lascia il posto alla colla sulla mattonella successiva");
            possoIncollare[p.getI()][p.getJ()].release(2);
        }
    }

    public static void main(String[] args) throws InterruptedException{
        Pavimento p = new PavimentoSem();
        p.test(8,8);
    }
}
