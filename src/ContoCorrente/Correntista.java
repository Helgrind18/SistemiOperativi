package ContoCorrente;

import java.util.Random;

public class Correntista implements Runnable {
    /* i correntisti sono dei thread che interagisono
     * tramite un oggetto ContoCorrente. i due metodi della
     * classe astratta permettono al correntista i esimo
     * di prelevare e depositare un importo*/
    private final static int MIN_ATTESA = 1;
    private final static int MAX_ATTESA = 3;
    private ContoCorrente cc; // oggetto mediante il quale aggiornano i valori
    private int importo;
    private int numeroOperazioni; // devono essere pari (richiesto dalla traccia)
    private Random random = new Random(); // questo valore servirà per fare attendere al correntista un tempo variabile fra due valori min e max attesa

    public Correntista(ContoCorrente cc, int importo, int numeroOperazioni) {
        this.cc = cc;
        this.importo = importo;
        if (numeroOperazioni % 2 != 0) throw new IllegalArgumentException("Il numero di operazioni deve essere pari");
        this.numeroOperazioni = numeroOperazioni;
    }

    @Override
    public void run() {
        //questo metodo serve ai vari correntisti per aggiornare l'importo
        try {
            for (int i = 0; i < numeroOperazioni; i++) {
                attesaCasuale();
                if (i % 2 == 0) {
                    cc.deposita(importo);
                } else
                    cc.preleva(importo);
            }
        } catch (InterruptedException e){
            System.out.println("Correntista: "+Thread.currentThread().getId()+" ha terminato le sue operazioni");
        }

    }

    private void attesaCasuale() throws InterruptedException {
        Thread.sleep((random.nextInt(MAX_ATTESA-MIN_ATTESA+1)+MIN_ATTESA));
    }
}
