package IlSemaforo;

import java.util.concurrent.TimeUnit;

public class Barman extends Thread{
    private IlSemaforo bar;
    public Barman(IlSemaforo ilSemaforo) {
        bar = ilSemaforo;
    }

    @Override
    public void run() {
        try {
            bar.preparaCocktail();
            int tipo0 = bar.ordinazioni[0];
            int tipo1 = bar.ordinazioni[1];
            TimeUnit.MILLISECONDS.sleep(tipo0);
            TimeUnit.MILLISECONDS.sleep(2L *tipo1);
            bar.chiudiBar();
        }catch (InterruptedException e){}
    }
}
