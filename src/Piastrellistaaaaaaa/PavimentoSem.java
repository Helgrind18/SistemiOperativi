package Piastrellistaaaaaaa;

import java.util.concurrent.Semaphore;

public class PavimentoSem extends Pavimento{
    private Semaphore [][] posoColla = new Semaphore[N][M];
    private Semaphore [][] posoMattonella = new Semaphore[N][M];
    private boolean [][] collaPresente = new boolean[N][M];
    private boolean [][] mattonellaPresente = new boolean[N][M];
    private Semaphore mutex = new Semaphore(1);

    public PavimentoSem() {
        for (int i = 0; i < M; i++) {
            posoColla[0][i] = new Semaphore(1);
        }
        for (int i = 1; i < posoColla.length; i++) {
            for (int j = 0; j < posoColla[0].length; j++) {
                posoColla[i][j] = new Semaphore(0);
            }
        }
        for (int i = 0; i < posoMattonella.length; i++) {
            for (int j = 0; j < posoMattonella[0].length; j++) {
                posoMattonella[i][j] = new Semaphore(0);
            }
        }
    }

    @Override
    protected String inizia(int t) throws InterruptedException {
        String start = cercaLavoro(t);
        if(start == null){
            return null;
        }
        Piastrellista p = (Piastrellista) Thread.currentThread();
        if(t == 0){
            posoColla[p.getI()][p.getJ()].acquire();
            System.out.println("Poso la colla sulla mattonella "+start);
            return start;
        }
        posoMattonella[p.getI()][p.getJ()].acquire();
        System.out.println("Poso la mattonella in "+start);
        return start;
    }

    private String cercaLavoro(int t) throws InterruptedException{
        mutex.acquire();
        if(t == 0){
            for (int i = 0; i < collaPresente.length; i++) {
                for (int j = 0; j < collaPresente[0].length; j++) {
                    if(!collaPresente[i][j]){
                        Piastrellista p = (Piastrellista) Thread.currentThread();
                        p.setI(i);
                        p.setJ(j);
                        collaPresente[i][j] = true;
                        mutex.release();
                        return "B_"+p.getI()+"_"+p.getJ();
                    }
                }
            }
            mutex.release();
            return null;
        }
        if(t == 1){
            for (int i = 0; i < mattonellaPresente.length; i++) {
                for (int j = 0; j < mattonellaPresente[0].length; j++) {
                    if(!mattonellaPresente[i][j]){
                        Piastrellista p = (Piastrellista) Thread.currentThread();
                        p.setI(i);
                        p.setJ(j);
                        mattonellaPresente[i][j] = true;
                        mutex.release();
                        return "B_"+p.getI()+"_"+p.getJ();
                    }
                }
            }
            mutex.release();
            return null;
        }
        mutex.release();
        return null;
    }

    @Override
    protected void finisci(int t, String b) throws InterruptedException {
        Piastrellista p = (Piastrellista) Thread.currentThread();
        if (t == 0){
            System.out.println("Ho terminato di posare la colla sul blocco "+b);
            posoMattonella[p.getI()][p.getJ()].release();
            return;
        }
        System.out.println("Ho terminato di posare la mattonella sul blocco "+b);
        if(p.getI() == N-1){
            System.out.println("Non sbloccherò nessuno al di sopra di me, io sono "+b);
            return;
        }
        posoColla[p.getI()+1][p.getJ()].release();
    }

    public static void main(String[] args) {
        Pavimento p = new PavimentoSem();
        p.test(8,8);
    }
}
