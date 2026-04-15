package CacciaAlTesoro;

import java.util.concurrent.Semaphore;

public class CacciaAlTesoroSem extends CacciaAlTesoro{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore [][] mappa = new Semaphore[N][M];
    private boolean giocoFinito = false;
    public CacciaAlTesoroSem() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                mappa[i][j] = new Semaphore(1,true);
            }
        }
    }

    @Override
    protected boolean iniziaRicerca(int x, int y) throws InterruptedException {
        if(giocoFinito){
            return false;
        }
        Cercatore c = (Cercatore) Thread.currentThread();
        mappa[c.getX()][c.getY()].acquire();
        return true;
    }

    @Override
    protected boolean terminaRicerca(int x, int y) throws InterruptedException {
        if(x == X && y == Y){
            giocoFinito = true;
            mappa[x][y].release();
            return true;
        }
        mappa[x][y].release();
        return false;
    }

    public static void main(String[] args) throws InterruptedException{
        CacciaAlTesoro cc = new CacciaAlTesoroSem();
        cc.test(20);
    }
}
