package SalaBowlinggg;

import java.util.*;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SalaBownlingSem extends SalaBowling {
    private Semaphore possoFornireInformazioni = new Semaphore(1);
    private List<String> giocatori = new ArrayList<>();
    private int prossimoGiocatore = 0;
    private Semaphore possoPreparare = new Semaphore(0);
    private Semaphore possoDepositare = new Semaphore(0);
    private Semaphore[] possoGiocare = new Semaphore[kAmici];
    private int[] tiri = new int[kAmici];
    private List<String> consegna = new LinkedList<>();

    public SalaBownlingSem() {
        for (int i = 0; i < kAmici; i++) {
            possoGiocare[i] = new Semaphore(0);
        }
    }

    @Override
    protected String fornisciInformazioni() throws InterruptedException {
        possoFornireInformazioni.acquire();
        giocatori.addLast(Thread.currentThread().getName() + "-" + Thread.currentThread().getId());
        if (giocatori.size() == kAmici) {
            System.out.println("Ci sono tutti --> " + giocatori);
            possoPreparare.release();
        } else {
            possoFornireInformazioni.release();
        }
        return Thread.currentThread().getName() + "-" + Thread.currentThread().getId();
    }

    private Random random = new Random();
    private final int minAttesa = 5;
    private final int maxAttesa = 10;

    @Override
    protected void preparaPartita() throws InterruptedException {
        possoPreparare.acquire();
        System.out.println("L'operatore si reca al magazzino a prendere le scarpe e prepara la pista");
        TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa - minAttesa + 1) + minAttesa));
        System.out.println("L'operatore ha preparato tutto, ora tocca ai giocatori");
        possoGiocare[prossimoGiocatore].release();
    }

    private final int maxTiri = 10;

    @Override
    protected void gioca(String info) throws InterruptedException {
        possoGiocare[prossimoGiocatore].acquire();
        System.out.println("Tocca a " + giocatori.get(prossimoGiocatore));
        System.out.println("Tiri --> "+ Arrays.toString(tiri));
        tiri[prossimoGiocatore]++;
        if(tiri[prossimoGiocatore] == maxTiri){
            possoDepositare.release();
            System.out.println("Permessi deposito = "+possoDepositare.availablePermits());
        }
        prossimoGiocatore = (prossimoGiocatore+1)%giocatori.size();
        possoGiocare[prossimoGiocatore].release();
    }

    @Override
    protected void deposita() throws InterruptedException {
        possoDepositare.acquire(kAmici);
        System.out.println("Ci sono tutti, ho queste persone davanti --> " + consegna);
        consegna.clear();
        possoFornireInformazioni.release(kAmici);
    }

    public static void main(String[] args) {
        SalaBowling s = new SalaBownlingSem();
        s.test();
    }
}
