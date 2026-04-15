package Casa;

import java.util.Arrays;
import java.util.concurrent.Semaphore;

public class CasaSem extends Casa {
    private int [] rigaAttuale = {0,0};
    private int numParente = 0;
    private Semaphore mutex = new Semaphore(1);
    private Semaphore mettiStrisciaMattoni = new Semaphore(0, true);
    private Semaphore mettiStrisciaCemento = new Semaphore(1, true);
    private Semaphore[] lavoro = {mettiStrisciaMattoni, mettiStrisciaCemento};

    @Override
    protected boolean inizia(int t) throws InterruptedException {
        lavoro[t].acquire();
        System.out.println("Lavoratore di tipo " + t + " inizia a lavorare, siamo in riga " + Arrays.toString(rigaAttuale) + " e stanno operando sulla parente numero " + numParente);
        if (!esisteLavoro(t)) {
            System.out.println("Ma non esiste un lavoro di tipo "+t);
            lavoro[1-t].release();
            lavoro[t].release();
            System.out.println("Allora sblocco l'altro e vedo se può lavorare");
            return false;
        }
        return true;
    }

    private boolean esisteLavoro(int t) throws InterruptedException {
        mutex.acquire();
        if (rigaAttuale[t] < 20 && numParente < 4) {
            System.out.println("C'è ancora del lavoro di tipo "+t+" da fare perchè " + Arrays.toString(rigaAttuale) + " " + numParente);
            mutex.release();
            return true;
        }
        mutex.release();
        return false;
    }

    @Override
    protected void termina(int t) throws InterruptedException {
        mutex.acquire();
        System.out.println("Il lavoratore di tipo " + t + " ha finito di lavorare alla riga " + Arrays.toString(rigaAttuale) + " appartenente alla parete " + numParente);
        rigaAttuale[t]++;
        if(t == 0){
            if (rigaAttuale[t] == 20){
                rigaAttuale[0] = 0;
                rigaAttuale[1] = 0;
                numParente++;
            }
        }
        mutex.release();
        lavoro[1 - t].release();
    }

    public static void main(String[] args) throws InterruptedException {
        Casa c = new CasaSem();
        c.test(20, 5, 7);
    }
}
