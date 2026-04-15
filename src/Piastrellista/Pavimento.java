package Piastrellista;

import Cassa.Cliente;

import java.util.LinkedList;

public abstract class Pavimento {
    public abstract String inizia(int T) throws InterruptedException;
    public abstract void finisci(int T, String b) throws InterruptedException;
    private LinkedList<Piastrellista> piastrellistas = new LinkedList<>();

    protected int base = 8;
    protected int altezza = 4;
    public void test(int piastrellistiA, int piastrellistiB) throws InterruptedException{
        for (int i = 0; i < base; i++) {
            Piastrellista p = new Piastrellista(this,0,i);
            piastrellistas.addLast(p);
            Piastrellista p1 = new Piastrellista(this,1,i);
            piastrellistas.addLast(p1);
            p.start();
            p1.start();
        }
        for(Piastrellista p : piastrellistas){
            p.join();
        }
        System.out.println("I piastrellisti hanno finito");
    }
}
