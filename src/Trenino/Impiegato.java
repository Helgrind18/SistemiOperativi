package Trenino;

import java.util.concurrent.TimeUnit;

public class Impiegato extends Thread{
    private Trenino t;
    public Impiegato(Trenino trenino) {
        t = trenino;
    }

    @Override
    public void run() {
        try {
            while(true){
                t.impFaiScendere();
                t.impFaiSalire();
                t.impMuovi();
                TimeUnit.SECONDS.sleep(1); // simulo una girata
            }
        }catch (InterruptedException e){}
    }
}
