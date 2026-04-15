package Casa;

import java.util.concurrent.TimeUnit;

public class Muratore extends Thread{
    private Casa c;
    private final int tipo;
    public Muratore(Casa casa, int tipo) {
        c = casa;
        this.tipo = tipo;
    }

    public int getTipo() {
        return tipo;
    }
    private boolean flag;
    @Override
    public void run() {
        try {
            while(true){
             //   attendi();
                flag = c.inizia(tipo);
                if(!flag){
                    System.out.println("Non sono più disponibili lavori di tipo "+tipo);
                    break;
                }
                //TimeUnit.SECONDS.sleep(1);
                c.termina(tipo);
               // TimeUnit.SECONDS.sleep(2);
            }
        }catch (InterruptedException e){}
    }

    private void attendi() throws InterruptedException {
        switch (tipo){
            case 0 : TimeUnit.SECONDS.sleep(1);
            case 1: TimeUnit.SECONDS.sleep(2);
            default: return;
        }
    }
}
