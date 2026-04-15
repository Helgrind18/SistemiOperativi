package CacciaAlTesoro;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cercatore extends Thread {
    private CacciaAlTesoro caccia;
    public Cercatore(CacciaAlTesoro cacciaAlTesoro) {
        caccia = cacciaAlTesoro;
    }
    private boolean [][] mappa = new boolean[50][70];
    private int x,y;
    private Random random = new Random();

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
    private boolean possoCercare = false;
    private boolean possoTerminare = false;

    @Override
    public void run() {
        try {
            while(true){
                genera(50,70);
                possoCercare = caccia.iniziaRicerca(x,y);
                if(!possoCercare){
                    System.out.println("Gioco terminato");
                    return;
                }
              //  TimeUnit.SECONDS.sleep(random.nextInt((3-2)+1)+1);
                possoTerminare = caccia.terminaRicerca(x,y);
                if(possoTerminare){
                    System.out.println("IL CERCATORE "+Thread.currentThread().getName()+" HA VINTO ");
                }
                else {
                    System.out.println("Il tesoro non si trova in posizione ("+x+";"+y+")");
                }
            }
        }catch (InterruptedException e){}
    }

    private void genera(int righe, int colonne) {
        while(true){
            x = random.nextInt(righe);
            y = random.nextInt(colonne);
            if(!mappa[x][y]){
                //se l'elemento è false allora non ho ancora visitato quell'elemento nella mappa
                mappa[x][y] = true;
                return;
            }
        }
    }
}
