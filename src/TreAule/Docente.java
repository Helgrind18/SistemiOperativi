package TreAule;

import java.util.concurrent.TimeUnit;

public class Docente extends Thread{
    private TreAule t;
    public Docente(TreAule treAule) {
        t = treAule;
    }
    public void run(){
        try {
            while (true){
                t.docenteChiama();
                //TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }
}
