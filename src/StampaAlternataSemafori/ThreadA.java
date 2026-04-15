package StampaAlternataSemafori;

import static StampaAlternataSemafori.StampaAlternata.mutex;

public class ThreadA extends ThreadStampa{
    public ThreadA(String stampa) {
        super("A");
    }

    @Override
    public void run() {
        //siccome sarà il primo thread a partire, ed in virtù del fatto che mutex abbia come permessi iniziali 0
        //devo solamente stampare e fare una release
        super.stampa();
        mutex.release();
        return;
    }
}
