package Piastrellistaaaa;

import java.util.concurrent.Semaphore;

public class PavimentoSem extends Pavimento {
    private Semaphore mutex = new Semaphore(1);
    private Semaphore[][] colla = new Semaphore[N][M];
    private Semaphore[][] mattonella = new Semaphore[N][M];
    private boolean[][] esisteColla = new boolean[N][M];
    private boolean[][] esisteMattonella = new boolean[N][M];

    public PavimentoSem() {
        for (int i = 0; i < M; i++) {
            colla[0][i] = new Semaphore(1);
        }
        for (int i = 1; i < N; i++) {
            for (int j = 0; j < M; j++) {
                colla[i][j] = new Semaphore(0);
            }
        }
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                mattonella[i][j] = new Semaphore(0);
            }
        }
    }

    @Override
    protected String inizia(int t) throws InterruptedException {
        Piastrellista p = (Piastrellista) Thread.currentThread();
        String start = trovaCella(t, p);
        if (start == null) {
            return null;
        }
        if (t == 0) {
            colla[p.getI()][p.getJ()].acquire();
        } else {
            mattonella[p.getI()][p.getJ()].acquire();
        }
        return "B_" + start;
    }


    private String trovaCella(int t, Piastrellista p) throws InterruptedException {
        String start = null;
        if (t == 0) {
            mutex.acquire();
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < M; j++) {
                    if (!esisteColla[i][j]) {
                        p.setI(i);
                        p.setJ(j);
                        esisteColla[i][j] = true;
                        start = p.getI() + "_" + p.getJ();
                        // System.out.println(start);
                        mutex.release();
                        return start;
                    }
                }
            }
            mutex.release();
            return null;
        } else {
            mutex.acquire();
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < M; j++) {
                    if (!esisteMattonella[i][j]) {
                        p.setI(i);
                        p.setJ(j);
                        esisteMattonella[i][j] = true;
                        start = p.getI() + "_" + p.getJ();
                        //   System.out.println(start);
                        mutex.release();
                        return start;
                    }
                }
            }
            mutex.release();
            return null;
        }
    }

    protected void finisci(int t, String b) throws InterruptedException {
        Piastrellista p = (Piastrellista) Thread.currentThread();
        if (t == 0) {
            System.out.println("Rilascio un permesso per mettere la mattonella sul blocco (" + p.getI() + ";" + p.getJ() + ")");
            mattonella[p.getI()][p.getJ()].release();
        } else {
            if (p.getI() >= N - 1) {
                System.out.println("Ho finito di mettere la mattonella sul blocco " + b + " e non rilascerò permessi oltre perchè sono alla fine");
                return;
            }
            System.out.println("Rilascio un permesso per mettere la colla sul blocco successivo perchè sul mio " + b + " ho finito");
            colla[p.getI() + 1][p.getJ()].release();
        }
    }

    private int elementiCompletati = 0;
    private int rigaAttuale = 0;

    @Override
    protected void finisci2(int t, String b) throws InterruptedException {
        Piastrellista p = (Piastrellista) Thread.currentThread();
        if (t == 0) {
            System.out.println("Rilascio un permesso per mettere la mattonella sul blocco (" + p.getI() + ";" + p.getJ() + ")");
            mattonella[p.getI()][p.getJ()].release();

        } else {
            mutex.acquire();
            elementiCompletati++;
            mutex.release();
            if (elementiCompletati == M) {
                mutex.acquire();
                rigaAttuale++;
                elementiCompletati = 0;
                mutex.release();
                sbloccaRiga();
            } else {
                mutex.release();
            }
        }
    }

    private void sbloccaRiga() {
        for (int i = 0; i < M; i++) {
            colla[rigaAttuale][i].release();
        }
    }


    public static void main(String[] args) throws InterruptedException {
        Pavimento p = new PavimentoSem();
        p.test();
    }
}
