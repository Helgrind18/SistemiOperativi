package Pistaaaaa;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Pilota extends Thread{
    private Pista p;
    private final int eta;
    public Pilota(Pista pista, int i) {
        p = pista;
        eta = i;
    }

    public int getEta() {
        return eta;
    }

    private Random random = new Random();
    private final int minTempo = 1;
    private final int maxTempo = 2;
    private int giri = 0;
    private int pista = -1;

    public int getPista() {
        return pista;
    }

    public void setPista(int pista) {
        this.pista = pista;
    }

    @Override
    public void run() {
        try {
            p.noleggia();
            giri = p.entraInPista();
            System.out.println("Giri da compiere per il pilota "+Thread.currentThread().getName()+ ": "+giri+" nella pista "+pista);
            while (giri > 0){
                TimeUnit.SECONDS.sleep(random.nextInt(maxTempo-minTempo+1)+minTempo);
                giri--;
                System.out.println("Il pilota "+Thread.currentThread().getName()+" ha compiuto un giro, rimanenti = "+giri);
            }
            System.out.println("Il pilota "+Thread.currentThread().getName()+" ha terminato i giri lascia la pista");
            p.lasciaPista();
            System.out.println("Il pilota riconsegna il goKart noleggiato, eta = "+eta+" e lascia l'autodromo");
            p.riconsegna();
        }catch (InterruptedException e){}
    }
}
