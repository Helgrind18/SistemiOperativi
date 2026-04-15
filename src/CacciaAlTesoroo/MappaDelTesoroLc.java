package CacciaAlTesoroo;

import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MappaDelTesoroLc extends MappaDelTesoro{
    private Lock l = new ReentrantLock();
    private Condition [][] mappa = new Condition[N][M];
    private LinkedList<Thread> [][] attese = new LinkedList[N][M];
    private boolean giocoTerminato;
    private boolean [][] cellaOccupata = new boolean[N][M]; // true --> la cella è già occupata da un cercatore, allora il thread corrente dovrà attendere in FIFO

    public MappaDelTesoroLc() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                attese[i][j] = new LinkedList<>();
                mappa[i][j] = l.newCondition();
            }
        }
    }

    @Override
    protected boolean iniziaRicerca(int x, int y) throws InterruptedException {
        l.lock();
        try {
            attese[x][y].addLast(Thread.currentThread());
            while(!possoCercare(x,y)){
                mappa[x][y].await();
            }
            attese[x][y].removeFirst();
            if(giocoTerminato){
                return false;
            }
            cellaOccupata[x][y] = true;
            return true;
        }finally {
            l.unlock();
        }
    }

    private boolean possoCercare(int x, int y) {
        return !cellaOccupata[x][y] && attese[x][y].getFirst().equals(Thread.currentThread());
    }

    @Override
    protected boolean terminaRicerca(int x, int y) throws InterruptedException {
        l.lock();
        try {
            if(giocoTerminato){
                return false;
            }
            cellaOccupata[x][y] = false;
            if(x == X && y == Y) {
                giocoTerminato = true;
                mappa[x][y].signalAll();
                return true;
            }
            mappa[x][y].signalAll();
            return false;
        }finally {
            l.unlock();
        }
    }

    public static void main(String[] args) {
        MappaDelTesoro m = new MappaDelTesoroLc();
        m.test(20);
    }
}
