package CacciaAlTesoroo;

import java.util.concurrent.Semaphore;

public class MappaDelTesoroSem extends MappaDelTesoro{
    private Semaphore [][] mappa = new Semaphore[N][M];
    private boolean giocoTerminato;
    private Semaphore mutex = new Semaphore(1);

    public MappaDelTesoroSem() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                mappa[i][j] = new Semaphore(1,true);
            }
        }
    }

    @Override
    protected boolean iniziaRicerca(int x, int y) throws InterruptedException {
        mutex.acquire();
        if(giocoTerminato){
            mutex.release();
            return false;
        }
        mutex.release();
        mappa[x][y].acquire();
        return true;
    }

    @Override
    protected boolean terminaRicerca(int x, int y) throws InterruptedException {
        mutex.acquire();
        if(giocoTerminato){
            mutex.release();
            return false;
        }
        mutex.release();
        if(x == X && y == Y){
            mutex.acquire();
            giocoTerminato = true;
            mutex.release();
            return true;
        }
        mappa[x][y].release();
        return false;
    }

    public static void main(String[] args) {
        MappaDelTesoro m = new MappaDelTesoroSem();
        m.test(20);
    }
}
