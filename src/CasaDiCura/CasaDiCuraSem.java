package CasaDiCura;

import java.util.concurrent.Semaphore;

public class CasaDiCuraSem extends CasaDiCura{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore salaAttesa = new Semaphore(maxPazientiInSala,true);
    private Semaphore iniziaOperazione = new Semaphore(0);
    private Semaphore finisciOperazione = new Semaphore(0);
    private Semaphore possoUscire = new Semaphore(0);
    @Override
    public void chiamaEIniziaOperazione() throws InterruptedException {
        iniziaOperazione.acquire();
        mutex.acquire();
      //  System.out.println("Il medico opera un paziente ");
        pazientiAttualiInSala --;
        mutex.release();
        finisciOperazione.release();
    }

    @Override
    public void fineOperazione() throws InterruptedException {
        finisciOperazione.acquire();
       // System.out.println("il paziente è stato operato e può uscire ");
        possoUscire.release();
    }

    @Override
    public void pazienteEntra() throws InterruptedException {
        salaAttesa.acquire();
        mutex.acquire();
        pazientiAttualiInSala++;
        System.out.println("Entra un paziente per l'operazione, ovvero "+Thread.currentThread().getName());
        mutex.release();
        iniziaOperazione.release();
    }

    @Override
    public void pazienteEsci() throws InterruptedException {
        possoUscire.acquire();
        System.out.println(Thread.currentThread().getName()+" esce");
        salaAttesa.release();
    }

    public static void main(String[] args) throws InterruptedException{
        CasaDiCura c = new CasaDiCuraSem();
        c.test(21);
    }
}
