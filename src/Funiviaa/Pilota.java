package Funiviaa;

import java.util.concurrent.TimeUnit;

public class Pilota extends Thread{
    private Funivia f;
    public Pilota(Funivia funivia) {
        f = funivia;
    }
    private final int tempoSalita = 5;
    private final int tempoDiscesa = 2;
    @Override
    public void run() {
        try {
            while (true){
                f.pilotaStart();
             //   TimeUnit.SECONDS.sleep(tempoSalita);
                f.pilotaEnd();
            //    TimeUnit.SECONDS.sleep(tempoDiscesa);
            }
        }catch (InterruptedException e){}
    }
}
