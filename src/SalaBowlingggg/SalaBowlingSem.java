package SalaBowlingggg;
import java.util.*;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;


public class SalaBowlingSem extends SalaBowling{
    private Semaphore possoFornireInfo = new Semaphore(1,true);
    private List<String> informazioni = new ArrayList<>();
    private Semaphore possoPrepararePartita = new Semaphore(0);
    private Semaphore possoDepositare = new Semaphore(0);
    private int prossimoGiocatore = 0;
    private Semaphore [] gioco = new Semaphore[kAmici];
    private int [] tiri = new int[kAmici];
    private int [] punteggio = new int[kAmici];
    private List<String> consegne = new LinkedList<>();

    public SalaBowlingSem() {
        for (int i = 0; i < kAmici; i++) {
            gioco[i] = new Semaphore(0);
        }
    }

    @Override
    protected String fornisciInformazioni() throws InterruptedException {
        possoFornireInfo.acquire();
        String info = Thread.currentThread().getName()+"-"+Thread.currentThread().getId();
        System.out.println("Entra il giocatore "+info);
        informazioni.addLast(info);
        if(informazioni.size() == kAmici){
            System.out.println("Ci sono tutti --> "+informazioni);
            System.out.println("Sblocco operatore");
            possoPrepararePartita.release();
        }
        else {
            possoFornireInfo.release();
        }
        return info;
    }

    private Random random = new Random();
    private final int minAttesa = 5;
    private final int maxAttesa = 10;
    private final int maxTiri = 10;
    @Override
    protected void preparaPartita() throws InterruptedException {
        possoPrepararePartita.acquire();
        int tempo = random.nextInt(maxAttesa-minAttesa+1)+minAttesa;
        System.out.println("L'operatore ha raccolto tutte le informazioni, ora prepara la partita, impiegherà "+tempo);
        TimeUnit.SECONDS.sleep(tempo);
        gioco[0].release();
    }

    @Override
    protected void gioca(String info) throws InterruptedException {
        gioco[informazioni.indexOf(info)].acquire();
        System.out.println("Ricordo lo scheduling --> "+informazioni);
        System.out.println("Tocca al giocatore --> "+info);
        tiri[informazioni.indexOf(info)]++;
        punteggio[informazioni.indexOf(info)] += random.nextInt(11);
        if(tiri[informazioni.indexOf(info)] == maxTiri){
            consegne.addLast(info);
            System.out.println("Il giocatore "+info+" ha terminato i tiri, si mette in coda per le consegne --> "+consegne);
            possoDepositare.release();
        }
        prossimoGiocatore = (prossimoGiocatore+1)%kAmici;
        System.out.println("Il prossimo giocatore sarà --> "+prossimoGiocatore);
        gioco[prossimoGiocatore].release();
    }

    @Override
    protected void deposita() throws InterruptedException {
        possoDepositare.acquire(kAmici);
        System.out.println("Tutti hanno finito, adesso riporto le scarpe a posto ");
        int max = Integer.MIN_VALUE;
        int index = -1;
        for (int i = 0; i < punteggio.length; i++) {
            if(punteggio[i] > max){
                max = punteggio[i];
                index = i;
            }
        }
        System.out.println("I punteggi della partita sono stati questi --> "+ Arrays.toString(punteggio));
        System.out.println("Dunque il migliore è --> "+index);
        consegne.clear();
    }
    public static void main(String[] args) throws InterruptedException{
        SalaBowling s = new SalaBowlingSem();
        s.test();
    }
}
