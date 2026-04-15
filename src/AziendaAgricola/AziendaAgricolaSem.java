package AziendaAgricola;

import java.util.concurrent.Semaphore;

public class AziendaAgricolaSem extends AziendaAgricola{
    private Semaphore mutex = new Semaphore(1); // questo semaforo serve per gestire la sezione critica, ossia modificare il numero dei sacchetti e l'incasso
    private Semaphore possoPagare = new Semaphore(1,true); // una sola persona per volta può pagare
    private Semaphore devoCaricare = new Semaphore(0); // questo semaforo serve al magazziniere, quando sarà pari al numero di sacchetti iniziali, allora dovrà intervenire
    private Semaphore possoRitirare ; //questo semaforo serve al cliente per fermarsi quando il magazzino sia vuoto
    public AziendaAgricolaSem(int numeroSacchetti) {
        super(numeroSacchetti);
        possoRitirare = new Semaphore(numeroSacchetti);
    }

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
        numeroSacchettiRitirati++;
        numeroSacchettiInMagazzino--;
        mutex.release();
        devoCaricare.release();
        possoRitirare.release();
    }

    @Override
    public void carica() throws InterruptedException {
        devoCaricare.acquire(numeroSacchettiIniziali);
        numeroSacchettiInMagazzino = numeroSacchettiIniziali;
    }

    public static void main(String[] args) throws InterruptedException {
        AziendaAgricola a = new AziendaAgricolaSem(200);
        a.test(100);
    }
}
