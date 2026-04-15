package TourFirenzeeeeee;

public class Turista extends Thread{
    private AgenziaViaggi a;
    public Turista(AgenziaViaggi agenziaViaggi) {
        a = agenziaViaggi;
    }

    @Override
    public void run() {
        try {
            a.turistaInizia();
            a.turistaFine();
        }catch (InterruptedException e){}
    }
}
