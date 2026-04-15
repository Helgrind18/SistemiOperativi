package Funiviaaaaa;

import java.util.concurrent.TimeUnit;

public class Pilota extends Thread{
    private Funivia f;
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
                System.out.println("Il pilota scende a valle");
                TimeUnit.SECONDS.sleep(2);
            }
        }catch (InterruptedException e){}
    }
}
