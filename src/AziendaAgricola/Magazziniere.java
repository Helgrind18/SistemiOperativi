package AziendaAgricola;

import java.util.concurrent.TimeUnit;

public class Magazziniere extends Thread {
    private AziendaAgricola azienda;
    public Magazziniere(AziendaAgricola aziendaAgricola) {
        azienda = aziendaAgricola;
    }

    @Override
    public void run() {
        while (true){
            try {
                azienda.carica();
                System.out.println("Il magazziniere sta caricando il magazzino");
                //TimeUnit.SECONDS.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
