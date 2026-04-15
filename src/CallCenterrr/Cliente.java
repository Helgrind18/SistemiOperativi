package CallCenterrr;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class Cliente extends Thread{
    private CallCenter cc;
    public Cliente(CallCenter cc){
        this.cc = cc;
    }
    private Random random = new Random();
    private final int minAttesa = 1;
    private final int maxAttesa = 3;
    private int IDoperatore ;

    public int getIDoperatore() {
        return IDoperatore;
    }
    public void setIDoperatore(int IDoperatore) {
        this.IDoperatore = IDoperatore;
    }



    @Override
    public void run() {
        try {
            cc.richiediAssistenza();
            System.out.println("Il cliente "+Thread.currentThread().getName()+" ha chiesto assistenza, ora la applica");
            TimeUnit.SECONDS.sleep(random.nextInt((maxAttesa-minAttesa)+1)+minAttesa);
            cc.terminaChiamata();
        }catch (InterruptedException e){}
    }
}
