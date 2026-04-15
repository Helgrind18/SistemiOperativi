package SalaBowlinggg;

public class Giocatore extends Thread{
    private SalaBowling s;
    public Giocatore(SalaBowling salaBowling) {
         s = salaBowling;
    }
    private final int maxTiri = 10;
    private int numTiri = 0;

    public int getNumTiri() {
        return numTiri;
    }

    public void setNumTiri(int numTiri) {
        this.numTiri = numTiri;
    }

    @Override
    public void run() {
        try {
            String info = s.fornisciInformazioni();
            while (numTiri < maxTiri) {
                s.gioca(info);
                numTiri++;
            }
          //  System.out.println("Il giocatore "+info+" ha terminato i suoi tiri, ora si mette in coda per consegnare le scarpe");
        }catch (InterruptedException e){}
    }
}
