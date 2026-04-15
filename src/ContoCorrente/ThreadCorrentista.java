package ContoCorrente;

import java.util.Random;

public class ThreadCorrentista extends Thread{
    private final static int MIN_ATTESA = 1;
    private final static int MAX_ATTESA = 3;
    private ContoCorrente cc; // oggetto mediante il quale aggiornano i valori
    private int importo;
    private int numeroOperazioni; // devono essere pari (richiesto dalla traccia)
    private Random random = new Random(); // questo valore servirà per fare attendere al correntista un tempo variabile fra due valori min e max attesa

    @Override
    public void run() {

    }
}
