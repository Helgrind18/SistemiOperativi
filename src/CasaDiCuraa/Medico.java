package CasaDiCuraa;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Medico extends Thread{
    private CasaDiCura c;
    public Medico(CasaDiCura casaDiCura) {
        c = casaDiCura;
    }

    @Override
    public void run() {
        try {
            while(true){
                c.chiamaEiniziaOperazione();
                int tempooperazione = new Random().nextInt(((4-2)+1)+2);
                System.out.println("Tempo: "+tempooperazione);
                TimeUnit.SECONDS.sleep(tempooperazione);
                c.fineOperazione();
                TimeUnit.SECONDS.sleep(2);
            }
        }catch (InterruptedException e){}
    }
}
