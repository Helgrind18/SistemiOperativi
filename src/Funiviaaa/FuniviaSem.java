package Funiviaaa;

import java.util.LinkedList;
import java.util.concurrent.Semaphore;

public class FuniviaSem extends Funivia{
    private Semaphore mutex = new Semaphore(1); // gestione sezione critica
    private Semaphore [] saleTipo = new Semaphore[tipi];
    private Semaphore [] scendeTipo = new Semaphore[tipi];
    private Semaphore faccioSalire = new Semaphore(1); // questo semaforo serve a far svegliare le persone di tipo "tipo"
    private Semaphore faccioScendere = new Semaphore(0); // una volta acquisiti i permessi su questo semaforo, andrò a permettere la discesa dei turisti
    private LinkedList<Long> idTuristi = new LinkedList<>();
    public FuniviaSem(){
        for (int i = 0; i < tipi; i++) {
            saleTipo[i] = new Semaphore(0);
            scendeTipo[i] = new Semaphore(0);
            //entrambi a 0 poichè sarà il pilota a svegliare quelli corretti
        }
    }
    @Override
    public void pilotaStart() throws InterruptedException {
        faccioSalire.acquire();
        System.out.println("Il pilota è a valle, devo sbloccare i tipi "+turno);
        if(turno == 0){
            saleTipo[turno].release(6);
        }
        else {
            saleTipo[turno].release(3);
        }
    }

    @Override
    public void pilotaEnd() throws InterruptedException {
        faccioScendere.acquire();
        System.out.println("Sono in cima, ci sono loro "+idTuristi);
        if(turno == 0){
            scendeTipo[turno].release(6);
        }
        else {
            scendeTipo[turno].release(3);
        }
    }

    @Override
    public void turistaSali(int tipo) throws InterruptedException {
        saleTipo[tipo].acquire();
        mutex.acquire();
        idTuristi.addLast(Thread.currentThread().threadId());
        System.out.println("Aggiungo un turista "+Thread.currentThread().getName());
        numTuristiAttuali[tipo]++;
        if(tipo == 1){
            numTuristiAttuali[tipo]++;
        }
        if(numTuristiAttuali[tipo] == numTuristiMax[tipo]){
            System.out.println("Capienza massima");
            faccioScendere.release();
        }
        mutex.release();
    }

    @Override
    public void turistaScendi(int tipo) throws InterruptedException {
        scendeTipo[tipo].acquire();
        mutex.release();
        System.out.println("Esce "+idTuristi.removeFirst());
        numTuristiAttuali[tipo] --;
        if(tipo == 1){
            numTuristiAttuali[tipo]--;
        }
        if(numTuristiAttuali[tipo] == 0){
            turno = (turno+1) % tipi;
            System.out.println(turno);
            faccioSalire.release();
        }
        mutex.release();
    }

    public static void main(String[] args) throws InterruptedException{
        Funivia f = new FuniviaSem();
        f.test(18,9);
    }
}
