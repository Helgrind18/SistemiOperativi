package Bar;

import java.util.concurrent.Semaphore;

public class BarSem extends Bar{
    private Semaphore [] attivita = {new Semaphore(1), new Semaphore(maxPostiBancone)};
    private Semaphore mutex = new Semaphore(1);
    @Override
    protected int scegli() throws InterruptedException {
        System.out.println("Entra una persona, sceglie l'operazione da effettuare");
        mutex.acquire();
        if(personeInFila[0] == 0){
            personeInFila[0]++;
            mutex.release();
            return 0;
        }
        if(personeAlBancone < maxPostiBancone){
            personeAlBancone++;
            mutex.release();
            return 1;
        }
        if(personeInFila[0] <= personeInFila[1]){
            personeInFila[0]++;
            mutex.release();
            return 0;
        }
        personeInFila[1]++;
        mutex.release();
        return 1;
    }

    @Override
    protected void inizia(int i) throws InterruptedException {
        attivita[i].acquire();
        System.out.println("La persona inizia l'attività "+i);
    }

    @Override
    protected void finisci(int i) throws InterruptedException {
        if(i == 1){
            mutex.acquire();
            personeAlBancone--;
            mutex.release();
        }
        System.out.println("La persona termina l'attività "+i);
        mutex.acquire();
        personeInFila[i]--;
        mutex.release();
        attivita[i].release();
    }

    public static void main(String[] args) throws InterruptedException{
        Bar b = new BarSem();
        b.test(20);
    }
}
