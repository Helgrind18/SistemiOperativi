package Funiviaaaa;

public class Turista extends Thread{
    private Funivia f;
    private int tipo;

    public Turista(Funivia funivia, int tipo) {
        f = funivia;
        this.tipo = tipo;
    }

    @Override
    public void run() {
        try {
            f.turistaSali(tipo);
            f.turistaScendi(tipo);
        }catch (InterruptedException e){}
    }
}
