package Museoo;

import java.util.concurrent.Semaphore;

public class MuseoSem extends Museo{
    private Semaphore inizioSA = new Semaphore(40,true);
    private Semaphore terminaSA = new Semaphore(0);
    private Semaphore inizioSD = new Semaphore(5,true);
    private Semaphore terminaSD = new Semaphore(0);
    @Override
    protected void visitaSA() throws InterruptedException {
        inizioSA.acquire();
        terminaSA.release();
    }

    @Override
    protected void terminaVisitaSA() throws InterruptedException {
        terminaSA.acquire();
        inizioSA.release();
    }

    @Override
    protected void visitaSD() throws InterruptedException {
        inizioSD.acquire();
        terminaSD.release();
    }

    @Override
    protected void terminaVisitaSD() throws InterruptedException {
        terminaSD.acquire();
        inizioSD.release();
    }

    public static void main(String[] args) throws InterruptedException{
        Museo m = new MuseoSem();
        m.test(60);
    }
}
