package Funivia;

import java.util.concurrent.TimeUnit;

public class Pilota extends Thread {
    Funivia f;
    public Pilota(Funivia funivia) {
        f = funivia;
    }

    @Override
    public void run() {
        try {
            while (true){
                f.pilotaStart();
                TimeUnit.SECONDS.sleep(5);
                f.pilotaEnd();
            }
        }catch (InterruptedException e){}
    }
}
