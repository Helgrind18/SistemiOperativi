package Piastrellistaaaaaa;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;

public class PavimentoSem extends Pavimento{
    private Semaphore mutex = new Semaphore(1);
    private boolean [][] colla = new boolean[N][M]; // colla[i][j] = false => non è stata piazzata la colla su quella cella
    private boolean [][] mattonella = new boolean[N][M];
    private Semaphore [][] piazzoColla = new Semaphore[N][M];
    private Semaphore [][] piazzoMattonella = new Semaphore[N][M];
    private int elementiCompleti =0;
    public PavimentoSem() {
        for (int i = 0; i < M; i++) {
            piazzoColla[0][i] = new Semaphore(1);
            piazzoMattonella[0][i] = new Semaphore(0);
        }
        for (int i = 1; i < N; i++) {
            for (int j = 0; j < M; j++) {
                piazzoColla[i][j] = new Semaphore(0);
                piazzoMattonella[i][j] = new Semaphore(0);
            }
        }
    }

    @Override
    protected String inizia(int t) throws InterruptedException {
        //vado alla ricerca del lavoro per il tipo t
        if(!cercaLavoro(t)){
            return null;
        }
        Piastrellista p = (Piastrellista) Thread.currentThread();
        int i = p.getI();
        int j = p.getJ();
        if(t == 0){
            piazzoColla[i][j].acquire();
            System.out.println("Piazzo la colla in ("+i+";"+j+")");
        }
        else {
            piazzoMattonella[i][j].acquire();
            System.out.println("Piazzo la mattonella in ("+i+";"+j+")");
        }
        return "B_"+i+"_"+j;
    }

    private boolean cercaLavoro(int t) throws InterruptedException{
        mutex.acquire();
        if(t == 0){
            for (int i = 0; i < colla.length; i++) {
                for (int j = 0; j < colla[0].length; j++) {
                    if(!colla[i][j]){
                        colla[i][j] = true;
                        Piastrellista p = (Piastrellista) Thread.currentThread();
                        p.setI(i);
                        p.setJ(j);
                        mutex.release();
                        return true;
                    }
                }
            }
            mutex.release();
            return false;
        }
        if(t == 1){
            for (int i = 0; i < mattonella.length; i++) {
                for (int j = 0; j < mattonella[0].length; j++) {
                    if(!mattonella[i][j]){
                        mattonella[i][j] = true;
                        Piastrellista p = (Piastrellista) Thread.currentThread();
                        p.setI(i);
                        p.setJ(j);
                        mutex.release();
                        return true;
                    }
                }
            }
            mutex.release();
            return false;
        }
        mutex.release();
        return false;
    }

    @Override
    protected void finisci(int t) throws InterruptedException{
        Piastrellista p = (Piastrellista) Thread.currentThread();
        if(t == 0){
            System.out.println("Ho terminato di piazzare la colla sul blocco "+p.getInizio()+" ora permetto il posaggio della mattonella");
            piazzoMattonella[p.getI()][p.getJ()].release();
            return;
        }
        if(t == 1){
            System.out.println("Ho terminato di posare la mattonella sul blocco "+p.getInizio()+" ora sblocco il blocco sopra di me (se posso)");
            if(p.getI() == N-1){
                System.out.println("Non sbloccherò nessuno perchè sopra di me non c'è nessuno");
                return;
            }
            mutex.acquire();
            elementiCompleti ++;
            System.out.println("Elementi completati = "+elementiCompleti);
            if(elementiCompleti == M){
                elementiCompleti = 0;
                System.out.println("Allora sblocco la riga "+(p.getI()+1));
                mutex.release();
                sbloccaRiga(p.getI()+1);
                return;
            }
            mutex.release();
        }
    }

    private void sbloccaRiga(int index) {
        for (int i = 0; i < M; i++) {
            piazzoColla[index][i].release();
        }
    }

    public static void main(String[] args) {
        Pavimento p = new PavimentoSem();
        p.test(8,8);
    }
}
