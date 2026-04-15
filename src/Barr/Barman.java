package Barr;

public class Barman extends Thread{
    private Bar b;
    public Barman(Bar bar) {
        b = bar;
    }

    @Override
    public void run() {
        try {
            b.preparaCocktail();
            b.chiudiBar();
        }catch (InterruptedException e){}
    }
}
