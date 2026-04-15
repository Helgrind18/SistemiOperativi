package BinariFerroviari;

import java.util.concurrent.TimeUnit;

public class Operaio extends Thread{
    private CantiereFerroviarioA cnt;
    private int tipo;
    public Operaio(CantiereFerroviarioA cantiereFerroviarioA, int i) {
        cnt = cantiereFerroviarioA;
        tipo = i;
    }

    @Override
    public void run() {
        try {
            while (true){
                cnt.lavora(tipo);
                System.out.println("Operaio prepara attrezzi ");
                attendi(tipo);
                cnt.termina(tipo);
                TimeUnit.SECONDS.sleep(1);
            }
        }catch (InterruptedException e){}
    }

    private void attendi(int tipo) throws InterruptedException {
        if(tipo == 0){
            TimeUnit.MILLISECONDS.sleep(2);
            return;
        }
        TimeUnit.MILLISECONDS.sleep(3);
    }
}
