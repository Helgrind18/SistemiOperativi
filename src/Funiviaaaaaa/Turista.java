package Funiviaaaaaa;

public class Turista extends Thread{
    private Funvia f;
    private int tipo;
    public Turista(Funvia funvia, int i) {
        f = funvia;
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
