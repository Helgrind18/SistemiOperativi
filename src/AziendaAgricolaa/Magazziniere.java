package AziendaAgricolaa;

import java.util.concurrent.TimeUnit;

public class Magazziniere extends Thread {
    private AziendaAgricola a;
    public Magazziniere(AziendaAgricola aziendaAgricola) {
        a = aziendaAgricola;
    }

    @Override
    public void run() {
        while (true){
            try {
                a.carica();
                TimeUnit.SECONDS.sleep(10);
            }catch (InterruptedException e){}
        }
    }
}
