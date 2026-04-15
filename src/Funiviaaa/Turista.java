package Funiviaaa;

import java.util.concurrent.TimeUnit;

public class Turista extends Thread{
    private Funivia f;
    private int id;
    public Turista(Funivia funivia, int tipo) {
        f = funivia;
        id = tipo;
    }

    @Override
    public void run() {
        try {
            f.turistaSali(id);
            TimeUnit.SECONDS.sleep(5);
            f.turistaScendi(id);
            TimeUnit.SECONDS.sleep(2);
        }catch (InterruptedException e ){}
    }
}
