package Funiviaaaaa;

public class Turista extends Thread{
    private Funivia f;
    private int tipo;
    public Turista(Funivia funivia, int i) {
         f = funivia;
         tipo = i;
    }

    @Override
    public void run() {
        try {
            f.turistaSali(tipo);
            f.turistaScendi(tipo);
        }catch (InterruptedException e){}
    }
}
