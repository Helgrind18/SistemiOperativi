package Boccaccio;

import java.util.Arrays;

public class Addetto extends Thread{
    private Boccaccio b;
    public Addetto(Boccaccio boccaccio) {
         b = boccaccio;
    }

    @Override
    public void run() {
        try {
            while(true){
                b.riempi();
                System.out.println("L'addetto ha riempito il boccaccio "+ Arrays.toString(b.caramelle));
            }
        }catch (InterruptedException e){}
    }
}
