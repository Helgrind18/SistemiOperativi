package Supermercato;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class CassaSem extends Cassa{
    Semaphore possoSvuotare = new Semaphore(1, true); //il cliente può svuotare il carrello
    Semaphore possoScansionare = new Semaphore(0, true); //il cassiere può scansionare i prodotti
    Semaphore possoPagare = new Semaphore(0, true); //il cliente può pagare
    Semaphore possoUscire = new Semaphore(0, true); //il cliente può uscire
    Semaphore mutex = new Semaphore(1); // per modificare la variabile condivisa
    int numeroProdotti = 0;
    public void svuotaCarrello(int N) throws InterruptedException {
        possoSvuotare.acquire();

        mutex.acquire();
        numeroProdotti = N;
        mutex.release();
        possoScansionare.release();
    }

    @Override
    public void scansiona() throws InterruptedException {
        //permette al cassiere di scansionare i prodotti che il cliente ha appena riversato sulla cassa. il cassiere impiega 5*n secondi per scansionare tutti
        //i prodotti presenti nel carrello
        possoScansionare.acquire();
        mutex.acquire();
        System.out.println("Il cassiere sta scansionando i "+numeroProdotti+" prodotti del cliente ");
        TimeUnit.MILLISECONDS.sleep(5*numeroProdotti);
        mutex.release();
        possoPagare.release();
    }

    @Override
    public void paga(int N) throws InterruptedException {
        possoPagare.acquire();
        System.out.println("Il cliente sta pagando "+5*N+" €");
        possoUscire.release();

    }

    @Override
    public void prossimoCliente() throws InterruptedException {
        possoUscire.acquire();
       // System.out.println("Il cliente sta uscendo ");
        possoSvuotare.release();
    }

    public static void main(String[] args) {
        Cassa c = new CassaSem();
        c.test(10);
    }
}
