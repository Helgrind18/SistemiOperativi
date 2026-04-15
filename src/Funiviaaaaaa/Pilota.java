package Funiviaaaaaa;

import java.util.concurrent.TimeUnit;

public class Pilota extends Thread{
    private Funvia f;
    public Pilota(Funvia funvia) {
        f = funvia;

    }

    @Override
    public void run() {
        try {
            while (true){
                f.pilotaStart();
                TimeUnit.MILLISECONDS.sleep(5);
                f.pilotaEnd();
                TimeUnit.MILLISECONDS.sleep(2);
            }
        }catch (InterruptedException e){}
    }
}
