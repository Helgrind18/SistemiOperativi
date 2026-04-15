package Supermercatoo;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class CassaSem extends Cassa{
    private Semaphore svuota = new Semaphore(1,true);
    private Semaphore scansiona = new Semaphore(0);
    private Semaphore possoPagare = new Semaphore(0);
    private Semaphore possoChiamare = new Semaphore(0);
    private Semaphore mutex = new Semaphore(0);
    private int n;
    @Override
    protected void svuotaCarrello(int N) throws InterruptedException {
        //System.out.println("Il cliente "+Thread.currentThread().getName()+" si accoda");
        svuota.acquire();
        n = N;
        System.out.println("Il cliente "+Thread.currentThread().getName()+" svuota il carrello");
        mutex.release();
        scansiona.release();
    }

    @Override
    protected void scansiona() throws InterruptedException {
        scansiona.acquire();
        TimeUnit.SECONDS.sleep(2);
        System.out.println("Il cassiere scansiona i prodotti ");
        possoPagare.release();
    }

    @Override
    protected void paga(int N) throws InterruptedException {
        possoPagare.acquire();
        System.out.println("Il cliente "+Thread.currentThread().getName()+" paga ");
        n = 0;
        System.out.println("Il cliente "+Thread.currentThread().getName()+" esce");
        possoChiamare.release();
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        possoChiamare.acquire();
        System.out.println("Il cassiere può chiamare un cliente ");
        svuota.release();
    }

    public static void main(String[] args) {
        Cassa c = new CassaSem();
        c.test(50);
    }
}
