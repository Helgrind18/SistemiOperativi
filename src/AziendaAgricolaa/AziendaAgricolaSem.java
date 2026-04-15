package AziendaAgricolaa;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class AziendaAgricolaSem extends AziendaAgricola{
    private Semaphore mutex = new Semaphore(1);
    private Semaphore possoCaricare = new Semaphore(0);
    private Semaphore possoRitirare = new Semaphore(numSacchiMax,true);
    private Semaphore possoPagare = new Semaphore(1,true);
    @Override
    public void paga(int numSacchi) throws InterruptedException {
        possoPagare.acquire();
        incasso += 3*numSacchi;
        possoPagare.release();
    }

    @Override
    public void ritira() throws InterruptedException {
        possoRitirare.acquire();
        mutex.acquire();
        numSacchiAttuali--;
        if(numSacchiAttuali == 0){
            System.out.println("Segnalo al magazziniere "+possoRitirare.availablePermits());
            possoCaricare.release();
        }
        // System.out.println("Il cliente "+Thread.currentThread().getName()+" ha ritirato un sacco, numeroSacchiRimanenti = "+numSacchiAttuali);
        System.out.println("Sacchetti = "+numSacchiAttuali);
        mutex.release();
    }

    @Override
    public void carica() throws InterruptedException {
        possoCaricare.acquire();
        mutex.acquire();
        numSacchiAttuali = numSacchiMax;
        System.out.println("Ripristino il numero dei sacchetti");
        mutex.release();
        possoRitirare.release(numSacchiMax);
    }

    public static void main(String[] args) throws InterruptedException{
        AziendaAgricola a = new AziendaAgricolaSem();
        a.test(100);
    }
}