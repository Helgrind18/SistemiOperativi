package SalaBowlingg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;

public class SalaBownlingSem extends SalaBownling {
    private Semaphore possoFornire = new Semaphore(1); // gestisco la sezione critica
    private ArrayList<String> informazioni = new ArrayList<>();
    private LinkedList<String> uscita = new LinkedList<>();
    private Semaphore possoPreparare = new Semaphore(0); // verrà sbloccato quando la lista sarà piena
    private Semaphore possoDepositare = new Semaphore(0); // verrà sbloccato quando tutti hanno lasciato le scarpe
    private Semaphore possoGiocare = new Semaphore(0, true);
    private int index = 0;
    private Semaphore mutex = new Semaphore(1);


    @Override
    public String fornisciInformazioni() throws InterruptedException {
        possoFornire.acquire();
        informazioni.addLast(Thread.currentThread().getName() + " - " + Thread.currentThread().getId());
        if (informazioni.size() == k) {
            System.out.println("Ci sono tutti, questo è l'ordine " + informazioni);
            possoPreparare.release();
        }
        possoFornire.release();
        return Thread.currentThread().getName() + " - " + Thread.currentThread().getId();
    }

    @Override
    public void preparaPartita() throws InterruptedException {
        possoPreparare.acquire();
        System.out.println("Preparo la partita");
        possoGiocare.release();
    }

    @Override
    public void gioca(String info) throws InterruptedException {
        mutex.acquire();
        if(!informazioni.get(index).equals(info)){
            //System.out.println("Non è il mio turno, io sono "+info+" e toccherebbe a "+informazioni.get(index));
            mutex.release();
            return;
        }
        mutex.release();
        possoGiocare.acquire();
        Giocatore g = (Giocatore) Thread.currentThread();
        g.setNumTiri(g.getNumTiri()+1);
        System.out.println("Effettua un tiro il giocatore " + info + " tiri effettuati da lui: " + g.getNumTiri());
        if (g.getNumTiri() == maxTiri) {
            System.out.println(info + " si mette in coda, davanti a lui ci sono " + uscita);
            uscita.addLast(info);
            possoDepositare.release();
        }
        index = (index + 1) % informazioni.size();
        System.out.println("Prossimo giocatore a tirare: " + informazioni.get(index));
        possoGiocare.release();
    }

    @Override
    public void deposita() throws InterruptedException {
        possoDepositare.acquire(k);
        System.out.println("Davanti a me ho questa fila " + uscita);
        uscita.clear();
        System.out.println("Le riporto al deposito");
    }

    public static void main(String[] args) throws InterruptedException {
        SalaBownling s = new SalaBownlingSem();
        s.test();
    }
}
