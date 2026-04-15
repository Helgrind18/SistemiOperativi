package Casello;

import java.util.LinkedList;
import java.util.List;

public abstract class Casello {
    protected abstract int scegliPorta() throws InterruptedException;
    protected abstract void paga() throws InterruptedException;

    protected final int Nporte = 7;
    protected final int tarrifa = 13;
    protected int incasso = 0;
    private List<Veicolo> veicoli = new LinkedList<>();
    protected void test(int numVeicoli) throws InterruptedException{
        for (int i = 0; i < numVeicoli; i++) {
            Veicolo v = new Veicolo(this);
            v.start();
            veicoli.addLast(v);
        }
        for(Veicolo v : veicoli){
            v.join();
        }
        System.out.println("Incasso: "+incasso);
    }
}
