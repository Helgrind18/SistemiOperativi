package Cassaaa;

import java.util.Arrays;
import java.util.concurrent.Semaphore;

public class CassaSem extends Cassa {
    private final int numCasse = 4;
    private Semaphore[] possoSvuotare = new Semaphore[numCasse];
    private Semaphore[] possoScansionare = new Semaphore[numCasse];
    private Semaphore[] possoPagare = new Semaphore[numCasse];
    private Semaphore[] possoChiamare = new Semaphore[numCasse];
    private Semaphore mutex = new Semaphore(1);
    private int [] personeInFila = new int[numCasse];

    public CassaSem() {
        for (int i = 0; i < numCasse; i++) {
            possoSvuotare[i] = new Semaphore(1, true);
            possoScansionare[i] = new Semaphore(0);
            possoPagare[i] = new Semaphore(0);
            possoChiamare[i] = new Semaphore(0);
        }
    }

    private int [] n = new int[numCasse];

    @Override
    protected void svuotaCarrello(int N) throws InterruptedException {
        Cliente c = (Cliente) Thread.currentThread();
        scegliCassa(c);
        possoSvuotare[c.getCassaAssociata()].acquire();
        System.out.println("Il cliente riversa i prodotti sulla cassa "+c.getCassaAssociata());
        mutex.acquire();
        n[c.getCassaAssociata()] = N;
        mutex.release();
        possoScansionare[c.getCassaAssociata()].release();
    }

    private void scegliCassa(Cliente c) throws InterruptedException{
        mutex.acquire();
        int min = Integer.MAX_VALUE;
        int index = -1;
        for (int i = 0; i < numCasse; i++) {
            if(personeInFila[i] < min){
                min = personeInFila[i];
                index = i;
            }
        }
        c.setCassaAssociata(index);
        personeInFila[c.getCassaAssociata()]++;
        System.out.println("Il cliente sceglie la cassa "+c.getCassaAssociata()+" perchè --> "+ Arrays.toString(personeInFila));
        mutex.release();
    }

    @Override
    protected void scansiona() throws InterruptedException {
        Cassiere c = (Cassiere) Thread.currentThread();
        possoScansionare[c.getNumero()].acquire();
        System.out.println("Il cassiere scansiona " + n[c.getNumero()] + " elementi");
        possoPagare[c.getNumero()].release();
    }

    private int incasso = 0;

    @Override
    protected void paga(int N) throws InterruptedException {
        Cliente c = (Cliente) Thread.currentThread();
        possoPagare[c.getCassaAssociata()].acquire();
        mutex.acquire();
        incasso += 5 * N;
        personeInFila[c.getCassaAssociata()]--;
        mutex.release();
        System.out.println("Il cliente paga " + (5 * N) + " prodotti, incasso: " + incasso);
        possoChiamare[c.getCassaAssociata()].release();
    }

    @Override
    protected void prossimoCliente() throws InterruptedException {
        Cassiere c = (Cassiere) Thread.currentThread();
        possoChiamare[c.getNumero()].acquire();
        System.out.println("Il cassiere chiama un nuovo cliente");
        possoSvuotare[c.getNumero()].release();
    }

    public static void main(String[] args) {
        Cassa c = new CassaSem();
        c.test(100);
    }
}
