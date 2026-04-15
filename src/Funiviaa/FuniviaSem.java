package Funiviaa;

import java.util.LinkedList;
import java.util.concurrent.Semaphore;

public class FuniviaSem extends Funivia{
    private Semaphore mutex = new Semaphore(1); // per gestire la sezoine critica
    private Semaphore pilotaPuoSalire = new Semaphore(1); // serve al pilota per sospendersi fintanto che non può salire, ovvero fintanto che la funivia non sia piena
    private Semaphore pilotaPuoScendere = new Semaphore(0); // serve al pilota per sospendersi fintanto che non può iniziare a scendere, ovvero fintanto che non siano scesi tutti i turisti dalla funivia
    private Semaphore [] salitaTuristi = {new Semaphore(0), new Semaphore(0)}; // permette ai turisti di tipo "tipo" di accedere alla funivia, si sospendono finchè: 1) non ci sono i permessi, 2) il pilota non permette loro l'accesso perchè il turno è del tipo opposto
    private Semaphore [] uscitaTuristi = {new Semaphore(0), new Semaphore(0)};
    private LinkedList<Thread> funivia = new LinkedList<>(); // serve per memorizzare tutti i turisti di tipo "tipo" attualmente in funivia, li stamperà il metodo pilotaEnd()
    @Override
    public void pilotaStart() throws InterruptedException {
        pilotaPuoSalire.acquire();
        System.out.println("Il pilota è a valle, attende che entrino i turisti di tipo "+numTurno % 2);
        if (numTurno % 2 == 0){
            salitaTuristi[0].release(6);
        }
        else {
            salitaTuristi[1].release(3);
        }
    }

    @Override
    public void pilotaEnd() throws InterruptedException {
        pilotaPuoScendere.acquire();
        System.out.println("Il pilota è arrivato in cima.\nErano presenti queste persone "+funivia);
        if (numTurno % 2 == 0){
            uscitaTuristi[0].release(6);
        }
        else {
            uscitaTuristi[1].release(3);
        }

    }

    @Override
    public void turistaSali(int tipo) throws InterruptedException {
        salitaTuristi[tipo].acquire();
        mutex.acquire();
        System.out.println("È salito un turista di tipo "+tipo);
        funivia.addLast(Thread.currentThread());
        super.postiAttualiFunivia++;
        if(tipo == 1){
            postiAttualiFunivia++;
        }
        if(postiAttualiFunivia == maxPostiFunivia){
            System.out.println("La funivia è piena "+funivia);
            pilotaPuoScendere.release();
        }
        mutex.release();
    }

    @Override
    public void turistaScendi(int tipo) throws InterruptedException {
        uscitaTuristi[tipo].acquire();
        mutex.acquire();
        postiAttualiFunivia--;
        if(tipo == 1){
            postiAttualiFunivia--;
        }
        if(postiAttualiFunivia == 0){
            System.out.println("La funivia è vuota, il controllo ripassa al pilota");
            pilotaPuoSalire.release();
            funivia.clear();
            numTurno++;
        }
        mutex.release();
    }

    public static void main(String[] args) throws InterruptedException {
        Funivia f = new FuniviaSem();
        f.test(24,12);
    }
}
