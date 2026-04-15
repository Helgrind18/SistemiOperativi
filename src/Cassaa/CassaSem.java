package Cassaa;

import java.util.Arrays;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class CassaSem extends Cassa{
    private Semaphore [] possoScansionare = new Semaphore[numCasse];
    private Semaphore [] possoRiversare = new Semaphore[numCasse]; // permetto ai clienti di riversare i prodotti in ordine Fifo
    private Semaphore [] possoPagare =new Semaphore[numCasse];// permetto al cliente di poter pagare, semaforo che verrà rilasciato dopo aver scansionato i prodotti
    private Semaphore [] possoChiamare = new Semaphore[numCasse]; // semaforo che mi permette di chiamare il cliente successivo
    private int prodottiNelCarrello ;

    private Semaphore mutex = new Semaphore(1);

    public CassaSem(){
        super();
        for (int i = 0; i < numCasse; i++) {
            possoScansionare[i] = new Semaphore(0);
            possoRiversare[i] = new Semaphore(1,true);
            possoPagare[i] = new Semaphore(0);
            possoChiamare[i] = new Semaphore(0);
        }
    }
    @Override
    public void svuotaCarrello(int n) throws InterruptedException {
        mutex.acquire();
        System.out.println("Il cliente "+Thread.currentThread().getName()+" vuole riversare i prodotti, devo scegliere la cassa con la coda minore "+ Arrays.toString(super.personeInFilaCassa));
        int cassaMinore = getMinore();
        Cliente c = (Cliente) Thread.currentThread();
        c.setCassaAssociata(cassaMinore);
        personeInFilaCassa[cassaMinore]++;
        mutex.release();
        possoRiversare[cassaMinore].acquire();
        System.out.println("Il cliente "+Thread.currentThread().getName()+" è riuscito a riversare "+n +" prodotti nella cassa "+cassaMinore);
        prodottiNelCarrello = n;
        possoScansionare[cassaMinore].release();
    }

    private int getMinore() {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;
        for (int i = 0; i < super.numCasse; i++) {
            if(min > super.personeInFilaCassa[i]){
                min = personeInFilaCassa[i];
                minIndex =i;
            }
        }
        return minIndex;
    }

    @Override
    public void scansiona() throws InterruptedException {
        Cassiere c = (Cassiere) Thread.currentThread();
        possoScansionare[c.getNumCassa()].acquire();
        System.out.println("Il cassiere "+c.getNumCassa()+" scansiona gli elementi");
        //TimeUnit.SECONDS.sleep(prodottiNelCarrello);
        mutex.acquire();
        prodottiNelCarrello = 0;
        mutex.release();
        System.out.println("Ora il cliente può pagare");
        possoPagare[c.getNumCassa()].release();

    }

    @Override
    public void paga(int n) throws InterruptedException {
        Cliente c = (Cliente) Thread.currentThread();
        possoPagare[c.getCassaAssociata()].acquire();
        System.out.println("Totale cliente = "+(5*n));
        incasso[c.getCassaAssociata()] += 5*n;
        personeInFilaCassa[c.getCassaAssociata()]--;
        possoChiamare[c.getCassaAssociata()].release();
    }

    @Override
    public void prossimoCliente() throws InterruptedException {
        Cassiere c = (Cassiere) Thread.currentThread();
        possoChiamare[c.getNumCassa()].acquire();
        System.out.println("Un cliente se n'è andato, ora chiamo l'altro ");
        possoRiversare[c.getNumCassa()].release();
    }

    public static void main(String[] args) throws InterruptedException{
        Cassa c = new CassaSem();
        c.test(20);
    }
}
