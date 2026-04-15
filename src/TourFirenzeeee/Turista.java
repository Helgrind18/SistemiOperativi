package TourFirenzeeee;

public class Turista extends Thread{
    private TourFirenze t;
    public Turista(TourFirenze tourFirenze) {
        t = tourFirenze;
    }

    @Override
    public void run() {
        try {
            t.turistaInizia();
            t.turistaFine();
        }catch (InterruptedException e){}
    }
}
