package Ferrovia;

import java.util.concurrent.TimeUnit;

public class Operaio extends Thread{
    private Ferrovia f;
    private int tipo;
    public Operaio(Ferrovia ferrovia, int i) {
        f = ferrovia;
        tipo = i;
    }
    private int index;

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    private int [] attesa = {2,3};
    @Override
    public void run() {
        try {
            while(true){
                attendi();
                f.lavora(tipo);
                f.termina(tipo);
                System.out.println("Ora l'operaio si riposa");
                TimeUnit.SECONDS.sleep(2);
            }
        }catch (InterruptedException e){}
    }

    private void attendi() throws InterruptedException{
        TimeUnit.SECONDS.sleep(attesa[tipo]);
    }
}
