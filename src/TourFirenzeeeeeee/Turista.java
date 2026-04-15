package TourFirenzeeeeeee;

public class Turista extends Thread{
    private TourFirenze tf;
    public Turista(TourFirenze tourFirenze) {
        tf = tourFirenze;
    }

    @Override
    public void run() {
        try {
            tf.turistaInizia();
            tf.turistaFine();
        }catch (InterruptedException e){}
    }
}
