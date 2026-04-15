package Cementificio;

import java.util.concurrent.TimeUnit;

public class Addetto extends Thread{
    private Cementificio c;
    public Addetto(Cementificio cementificio) {
        c = cementificio;
    }

    @Override
    public void run() {
        try {
            while (true){
                c.iniziaRifornimento();
                TimeUnit.SECONDS.sleep(1);
                c.terminaRifornimento();
            }
        }catch (InterruptedException e){}
    }
}
