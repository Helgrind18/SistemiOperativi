package Treninooo;

import java.util.concurrent.TimeUnit;

public class Impiegato extends Thread{
    private Trenino t;
    public Impiegato(Trenino trenino) {
        t = trenino;
    }

    @Override
    public void run() {
        try {
            while (true){
                t.impFaiScendere();
                t.impFaiSalire();
                TimeUnit.MILLISECONDS.sleep(2);
                t.impMuovi();
            }
        }catch (InterruptedException e){}
    }
}
