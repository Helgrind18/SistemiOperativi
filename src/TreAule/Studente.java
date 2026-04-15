package TreAule;

import java.util.concurrent.TimeUnit;

public class Studente extends Thread{
    private TreAule t;
    private int aula;
    public Studente(TreAule treAule) {
        t = treAule;
    }

    public int getAula() {
        return aula;
    }

    public void setAula(int aula) {
        this.aula = aula;
    }

    @Override
    public void run() {
        try {
            t.studenteInizia();
            TimeUnit.SECONDS.sleep(3);
            t.studenteFinisce();
        }catch (InterruptedException e){}
    }
}

