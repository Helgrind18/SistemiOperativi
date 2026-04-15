package TourFirenzeeeee;

public class Turista extends Thread{
    private AgenziaTuristi ag;

    public Turista(AgenziaTuristi agenziaTuristi) {
        ag = agenziaTuristi;

    }

    @Override
    public void run() {
        try {
            ag.turistaInizia();
            ag.turistaFine();
        }catch (InterruptedException e){}
    }
}
