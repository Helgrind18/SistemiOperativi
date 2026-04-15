package CasaDiCura;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Medico extends Thread {
    private CasaDiCura c;
    public Medico(CasaDiCura casaDiCura) {
        this.c = casaDiCura;
    }

    private Random random = new Random();
    private final int min = 2;
    private final int max = 4;

    @Override
    public void run() {
        try {
            while (true){
                c.chiamaEIniziaOperazione();
               // TimeUnit.SECONDS.sleep(random.nextInt((max-min)+min)+1);
                c.fineOperazione();
              //  TimeUnit.SECONDS.sleep(2);
            }
        }catch (InterruptedException e){}
    }
}
