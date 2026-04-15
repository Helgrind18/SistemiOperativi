package SalaBowling;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.concurrent.Semaphore;

public class SalaBownlingSem extends SalaBowling {
    private Semaphore mutex = new Semaphore(1); //per gestire la sezione critica
    private Semaphore raccoltaInformazioni = new Semaphore(0); // l'operatore non si sblocca finchè non ha raccolto tutte le informazioni
    private Semaphore possoDepositare = new Semaphore(0); //permette all'operatore di depositare tutte le scarpe
    private Semaphore[] mioTurno;
    private LinkedList<Thread> codaRitiro = new LinkedList<>();
    private int index = 0; // il giocatore successivo a giocare
    private int perm = 0;
    private int giocatoriEntrati = 0;

    public SalaBownlingSem(int kGiocatori) {
        super(kGiocatori);
        mioTurno = new Semaphore[kGiocatori];
        for (int i = 0; i < kGiocatori; i++) {
            mioTurno[i] = new Semaphore(0);
        }
    }

    @Override
    public String fornisciInformazioni() throws InterruptedException {
        mutex.acquire();
        for (int i = 0; i < giocatori.length; i++) {
            if (giocatori[i].equals(" ")) {
                Giocatore g = (Giocatore) Thread.currentThread(); // sono sicuro che si possa fare in quanto l'unico Thread a chiamare questo metodo è il giocatore
                giocatori[i] = g.getNome() + "-" + g.getNumeroScarpeGiocatore();
                giocatoriEntrati++;
                //System.out.println("giocatori entrati = "+giocatoriEntrati+" "+ Arrays.toString(giocatori));
                if(giocatoriEntrati == giocatori.length){
                raccoltaInformazioni.release();
                }
                mutex.release();
             //   System.out.println(Arrays.toString(giocatori));
                return giocatori[i];
            }
        }

        return "";
    }

    @Override
    public void preparaPartita() throws InterruptedException {
        raccoltaInformazioni.acquire(); // l'operatore acquisisce il permesso da tutti i giocatori, e solo dopo può iniziare a preparare
        System.out.println("L'operatore si reca al deposito a prelevare le scarpe e prepara la pista");
        System.out.println(Arrays.toString(giocatori));
        mioTurno[0].release();//diamo la possibilità al primo arrivato di giocare
    }

    @Override
    public void gioca(String info) throws InterruptedException {
        if(giocatori[index].equals(info)){
            mioTurno[index].acquire();
            System.out.println("Qui con giocatori["+index+"] = "+giocatori[index]+" //// info = "+info);
            index = (index + 1) % giocatori.length; // aumentiamo l'indice del semaforo per sbloccare il giocatore successivo
            Giocatore g = (Giocatore) Thread.currentThread();
            g.setNumLanci(g.getNumLanci()-1);
            System.out.println("Ho decrementato il numero di lanci di "+g.getNome()+" = "+g.getNumLanci());
            //System.out.println("Index dopo incremento = "+index);
            if(g.getNumLanci() == 0){
                System.out.println("RILASCIO UN PERMESSO");
                mutex.acquire();
                codaRitiro.addLast(Thread.currentThread());
                System.out.println("Coda ritiro = "+codaRitiro);
                perm++;
                possoDepositare.release();
                mutex.release();
            }
            mioTurno[index].release();
            return;
        }

        return;
    }

    @Override
    public void deposita() throws InterruptedException {
        possoDepositare.acquire(giocatoriEntrati);
        System.out.println("Coda ritiri = "+codaRitiro);
        codaRitiro.clear();
        System.out.println(codaRitiro);
        System.out.println("La coda ritiri è vuota");
    }

    public static void main(String[] args) throws InterruptedException {
        SalaBowling sb = new SalaBownlingSem(4);
        sb.test(4);
    }
}
