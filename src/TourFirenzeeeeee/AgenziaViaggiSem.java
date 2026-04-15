package TourFirenzeeeeee;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class AgenziaViaggiSem extends AgenziaViaggi{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore possoEntrare = new Semaphore(maxTuristi,true);
    private Semaphore possoUscire = new Semaphore(0);
    private Semaphore attendo = new Semaphore(0);
    private int turistiAttuali =0;
    @Override
    protected void attendiFormazioneGruppo() throws InterruptedException {
        attendo.acquire();

    }

    @Override
    protected void visitaInizia() throws InterruptedException {
        System.out.println("Parte uno");
        TimeUnit.SECONDS.sleep(1);
        System.out.println("Ora pausa");
        TimeUnit.SECONDS.sleep(1);
        System.out.println("Parte due");
        TimeUnit.SECONDS.sleep(1);
    }

    @Override
    protected void visitaFine() throws InterruptedException {
        System.out.println("La visita è terminata, sblocco i turisti ");
        possoUscire.release(maxTuristi);
    }

    @Override
    protected void turistaInizia() throws InterruptedException {
        possoEntrare.acquire();
        mutex.acquire();
        turistiAttuali++;
        System.out.println("Entra un turista --> "+turistiAttuali);
        mutex.release();
        if(turistiAttuali == maxTuristi){
            System.out.println("Ci sono tutti, sblocco la guida ");
            attendo.release();
        }
    }

    @Override
    protected void turistaFine() throws InterruptedException {
        possoUscire.acquire();
        mutex.acquire();
        turistiAttuali--;
        System.out.println("Esce una persona --> "+turistiAttuali);
        mutex.release();
        if(turistiAttuali == 0){
            System.out.println("Sblocco l'entrata ad altri turisti");
            possoEntrare.release(maxTuristi);
        }
    }

    public static void main(String[] args) {
        AgenziaViaggi a = new AgenziaViaggiSem();
        a.test(40);
    }
}
