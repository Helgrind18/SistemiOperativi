package TreAule;

import java.util.Arrays;
import java.util.concurrent.Semaphore;

public class TreAuleSem extends TreAule {
    private Semaphore mutex = new Semaphore(1);
    private Semaphore possoChiamare = new Semaphore(80+60+40);
    private Semaphore possoIniziare = new Semaphore(0, true);

    @Override
    protected void studenteInizia() throws InterruptedException {
        possoIniziare.acquire();
        Studente s = (Studente) Thread.currentThread();
        assegnaAula(s);
        mutex.acquire();
        capienza[s.getAula()]--;
        System.out.println("Entra uno studente nell'aula "+s.getAula()+" --> "+ Arrays.toString(capienza));
        mutex.release();
    }

    private void assegnaAula(Studente s) throws InterruptedException{
        mutex.acquire();
        while(capienza[index] == 0){
            index = (index+1) % capienza.length;
        }
        s.setAula(index);
        index = (index+1)%capienza.length;
        System.out.println("Prossimo indice --> "+index);
        mutex.release();
    }

    @Override
    protected void studenteFinisce() throws InterruptedException {
        Studente s = (Studente) Thread.currentThread();
        mutex.acquire();
        capienza[s.getAula()]++;
        System.out.println("Uno studente assegnato all'aula "+s.getAula()+" ha finito, esce e permette ad un altro studente di entrare --> "+ Arrays.toString(capienza));
        mutex.release();
        possoChiamare.release();
    }

    @Override
    protected void docenteChiama() throws InterruptedException {
        possoChiamare.acquire();
        System.out.println("Chiamo uno studente");
        possoIniziare.release();
    }

    private boolean trovaAula() throws InterruptedException {
        mutex.acquire();
        int cnt = 0;
        for (int i = 0; i < capienza.length; i++) {
            if(capienza[i] == 0){
                cnt++;
            }
        }
        return cnt == capienza.length;
    }

    public static void main(String[] args) {
        TreAule t = new TreAuleSem()    ;
        t.test(200);
    }
}
