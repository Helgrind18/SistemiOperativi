package Supermercato;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cassiere extends Thread{
    private Cassa cassa;
    public Cassiere(Cassa cassa) {
        this.cassa = cassa;
    }

    @Override
    public void run() {
        while (true) {
            try {
                cassa.scansiona();
                cassa.prossimoCliente();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


}
