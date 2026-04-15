package IlSemaforo;

import java.util.Random;

public class Cliente extends Thread{
    private IlSemaforo bar;
    private int tipo;
    private Random random = new Random();
    public Cliente(IlSemaforo ilSemaforo, int tipo) {
        bar = ilSemaforo;
        this.tipo = tipo;
    }

    @Override
    public void run() {
        try {
            bar.ordinaCocktail(tipo);
            bar.beviEpaga(tipo);
        }catch (InterruptedException e){}
    }
}
