package Funivia;

import java.util.ListIterator;
import java.util.concurrent.Semaphore;

public class FuniviaSem extends Funivia {
    private Semaphore mutex = new Semaphore(1);
    private Semaphore salgoApiedi = new Semaphore(0);
    private Semaphore salgoInBici = new Semaphore(0);
    private Semaphore scendoAPiedi = new Semaphore(0);
    private Semaphore scendoInBici = new Semaphore(0);
    private Semaphore permettoSalita = new Semaphore(0);
    private Semaphore permettoDiscesa = new Semaphore(0);
    private int numeroTurno = 0;
    @Override
    public void pilotaStart() throws InterruptedException {
        if(numeroTurno % 2 == 0){
            salgoApiedi.release(6);
            permettoSalita.acquire();
            System.out.println("Sono saliti tutti i turisti a piedi \n"+super.funivia+" inizio la salita!");
            scendoAPiedi.release(6);
            return;
        }
        salgoInBici.release(3);
        permettoSalita.acquire();
        System.out.println("Sono saliti tutti i turisti in bici \n"+super.funivia+" inizio la salita!");
        scendoInBici.release(3);
    }

    @Override
    public void pilotaEnd() throws InterruptedException {
        permettoDiscesa.acquire();
        System.out.println("Faccio scendere i passeggeri che sono \n"+super.funivia);
        ListIterator<Thread> lit = funivia.listIterator();
        while (lit.hasNext()){
            Turista curr = (Turista) lit.next();
            System.out.println("Scende "+curr+"\n");
            lit.remove();
        }
        System.out.println("Ho fatto scendere tutti, la funivia è vuota "+super.funivia);
        numeroTurno ++ ;
        System.out.println("Turno successivo = "+numeroTurno);
    }

    @Override
    public void turistaSali(int t) throws InterruptedException {
        //devono salire solo turisti di tipo t
        if( t == 0 ){
            salgoApiedi.acquire();
            mutex.acquire();
            System.out.println("Sale un turista a piedi");
            POSTI_FUNIVIA -- ;
            funivia.add(Thread.currentThread()); // il turista corrente che chiama il metodo
            mutex.release(); // ho finito di modificare la sezione critica
            if(POSTI_FUNIVIA == 0){
                permettoSalita.release(); // così sblocco il semaforo del pilota fermo in attesa della salita di tutti
            }
            return;
        }
        // t == 1
        salgoInBici.acquire();
        mutex.acquire();
        System.out.println("Sale un turista in bici");
        POSTI_FUNIVIA -- ;
        POSTI_FUNIVIA -- ;
        funivia.add(Thread.currentThread());
        mutex.release();
        if(POSTI_FUNIVIA == 0){
            permettoSalita.release();
        }
        return;
    }

    @Override
    public void turistaScendi(int t) throws InterruptedException {
        if(t == 0){
            scendoAPiedi.acquire();
            mutex.acquire();
            POSTI_FUNIVIA ++;
            mutex.release();

        }
        else{
            scendoInBici.acquire();
            mutex.acquire();
            POSTI_FUNIVIA ++;
            POSTI_FUNIVIA ++;
            mutex.release();
        }
        if(POSTI_FUNIVIA == 6){
            permettoDiscesa.release();
        }
    }

    public static void main(String[] args) {
        Funivia f = new FuniviaSem();
        f.test(18,9);

    }
}
