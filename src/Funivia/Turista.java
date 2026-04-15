package Funivia;

public class Turista extends Thread {
    private Funivia f ;
    private int ID;
    private int i;
    public Turista(Funivia funivia, int ID, int i) {
        f = funivia;
        this.ID = ID;
        this.i = i;
    }

    @Override
    public void run() {
        try {
            f.turistaSali(ID);
            System.out.println("Il turista "+ID+" con numero "+i+" è salito sulla funivia");
            f.turistaScendi(ID);
            System.out.println("Il turista "+ID+" con numero "+i+" è sceso dalla funivia");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return "Turista di tipo "+ID+" con numero "+i+"\n";
    }
}
