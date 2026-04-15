package StampaAlternataSemafori;

import java.util.concurrent.Semaphore;

public class StampaAAB {
    //si realizzi un'applicazione multithread la quale stampi a video la stringa AAB per un numero di secondi
    //arbitrario. sincronizzare i thread nel caso in cui:
    //condividono solo dei semafori
    //condividono dei semafori e delle variabili condivise (ossia le stampe si basano su un contatore)
    static int N = 2;
    static Semaphore mutexA = new Semaphore(N); // 2 perchè A farà due acquire, mentre B solo una
    static Semaphore mutexB = new Semaphore(0);

    static class ThreadASem extends ThreadStampa {

        public ThreadASem(String stampa) {
            super(stampa);
        }

        @Override
        public void run() {
            try {
                mutexA.acquire();
                stampa(); // solo una stampa per thread
                mutexB.release();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


    }

    static class ThreadBSem extends ThreadStampa {

        public ThreadBSem(String stampa) {
            super(stampa);
        }

        @Override
        public void run() {
            //se sono all'interno di questo metodo, o ci entro con il semaforo pari a 0, quindi B deve aspettare
            //che A faccia 2 volte le stampe, oppure semaforo pari ad 1, quindi b esegue le stampe e deve rilasciare
            //i permessi ad A
            try {
                mutexB.acquire(N);
                stampa();
                System.out.print(" ");
                mutexA.release(N);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        while (true) {
            ThreadStampa a = new ThreadASem("A");
            ThreadStampa b = new ThreadBSem("B");
            a.start();
            b.start();
            Thread.sleep(1000);
        }
    }

}
