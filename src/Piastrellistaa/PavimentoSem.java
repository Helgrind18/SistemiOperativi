package Piastrellistaa;

import java.util.concurrent.Semaphore;

public class PavimentoSem extends Pavimento{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore [][] possoIncollare = new Semaphore[righe][colonne];
    private Semaphore [][] possoPosare = new Semaphore[righe][colonne];
    private Semaphore possoFinire = new Semaphore(1);
    public PavimentoSem(){
        for (int j = 0; j < colonne; j++) {
            possoIncollare[0][j] = new Semaphore(2);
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
    public String inizia(int t) throws InterruptedException {
        mutex.acquire();
        String inizio = null;
        Piastrellista p = (Piastrellista) Thread.currentThread();
        if(p.getRigaPiastrellista() >= righe){
            mutex.release();
            return inizio;
        }
        cercaElementoFalse(t,p);
        int i = p.getRigaPiastrellista();
        int j = p.getColonnaAssociata();
        System.out.println("("+i+","+j+") "+t);
        if (t == 0){
            possoIncollare[i][j].acquire(2);
            colla[i][j] = true;
            System.out.println("Colla");
            stampaMatrice(t);
            inizio = "B_"+i+"_"+j;
            mutex.release();
            return inizio;
        }
        possoPosare[i][j].acquire();
        mattonelle[i][j] = true;
        System.out.println("Mattonelle");
        stampaMatrice(t);
        inizio = "B_"+i+"_"+j;
        mutex.release();
        return inizio;
    }
    @Override
    public void finisci(int t, String b) throws InterruptedException {
        possoFinire.acquire();
        Piastrellista p = (Piastrellista) Thread.currentThread();
        int i = p.getRigaPiastrellista();
        int j = p.getColonnaAssociata();
        if(t == 0){
            possoPosare[i][j].release();
            possoIncollare[i+1][j].release();
        }
        else {
            possoIncollare[i+1][j].release();
        }
        possoFinire.release();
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
                    System.out.print(mattonelle[i][j]+" ");
                }
                System.out.println();
            }
        }
    }

    private void cercaElementoFalse(int t,Piastrellista p) {
        if(t == 0){
            for (int i = 0; i < righe; i++) {
                for (int j = 0; j < colonne; j++) {
                    if(!colla[i][j]){
                        p.setRigaPiastrellista(i);
                        p.setColonnaAssociata(j);
                        return;
                    }
                }
            }
        }
            for (int i = 0; i < righe; i++) {
                for (int j = 0; j < colonne; j++) {
                    if(!mattonelle[i][j]){
                        p.setRigaPiastrellista(i);
                        p.setColonnaAssociata(j);
                        return;
                    }
                }
            }
    }

    public static void main(String[] args) throws InterruptedException{
        Pavimento p = new PavimentoSem()    ;
        p.test(8,4);
    }

}
