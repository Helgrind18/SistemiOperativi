package SalaBowlinggggg;

public class Operatore extends Thread{
    private SalaBowling s;
    public Operatore(SalaBowling salaBowling) {
        s = salaBowling;
    }

    @Override
    public void run() {
        try {
            while (true){
                s.preparaPartita();
                s.deposita();
            }
        }catch (InterruptedException e){}
    }
}
