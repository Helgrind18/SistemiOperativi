package StampaAlternataSemafori;

import static StampaAlternataSemafori.StampaAlternata.mutex;

public class ThreadB extends ThreadStampa{
    public ThreadB(String stampa) {
        super("B");
    }

    @Override
    public void run() {
        //questo sarà il secondo thread a partire, quindi devo fare acquire sul semaforo e verificare (implicitamente)
        //che non sia < 0, e poi effettuare le operazioni
        try {
            mutex.acquire();
            super.stampa();
            mutex.release();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
