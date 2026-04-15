package Muratori;

import java.util.concurrent.Semaphore;

public class CasaSem extends Casa {
    private Semaphore mutex = new Semaphore(1);
    private boolean [][] mattoni = new boolean[N][N];
    private boolean [][] cemento = new boolean[N][N];
    private Semaphore [] lavori = {new Semaphore(1,true), new Semaphore(0,true)};
    private int pareteCorrente = 0;
    private int rigaAttuale = 0;
    @Override
    protected boolean inizia(int t) throws InterruptedException {
        lavori[t].acquire();
        if(!trovaLavoro(t)){
            lavori[1-t].release();
            return false;
        }
        System.out.println("Ho iniziato un lavoro di tipo "+t+" sulla parete "+pareteCorrente+" e sulla riga "+rigaAttuale);
        return true;
    }

    private boolean trovaLavoro(int t) throws InterruptedException {
        mutex.acquire();
        if(pareteCorrente == 4){
            mutex.release();
            return false;
        }
        if(t == 0){
            for (int i = 0; i < mattoni.length; i++) {
                for (int j = 0; j < mattoni.length; j++) {
                    if(!mattoni[i][j]){
                        mattoni[i][j] = true;
                        mutex.release();
                        return true;
                    }
                }
            }
            mutex.release();
            return false;
        }
        if(t == 1){
            for (int i = 0; i < cemento.length; i++) {
                for (int j = 0; j < cemento.length; j++) {
                    if(!cemento[i][j]){
                        cemento[i][j] = true;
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
    protected void termina(int t) throws InterruptedException{
        if(t == 0){
            System.out.println("Ho terminato di posare il cemeneto sulla parete "+pareteCorrente+" e sulla riga "+rigaAttuale);
            lavori[1-t].release();
        }
        else {
            System.out.println("Ho posizionato il mattone sulla parete "+pareteCorrente+" sulla riga "+rigaAttuale);
            if(rigaAttuale == N-1){
                mutex.acquire();
                rigaAttuale = 0;
                pareteCorrente++;
                mutex.release();
                resettaMatrici();
            }
            else {
                mutex.acquire();
                rigaAttuale++;
                mutex.release();
            }
            lavori[1-t].release();
        }
    }

    private void resettaMatrici() throws InterruptedException{
        mutex.acquire();
        for (int i = 0; i < mattoni.length; i++) {
            for (int j = 0; j < mattoni.length; j++) {
                mattoni[i][j] = false;
                cemento[i][j] = false;
            }
        }
        mutex.release();
    }

    public static void main(String[] args) {
        Casa c = new CasaSem();
        c.test(5,7);
    }
}
