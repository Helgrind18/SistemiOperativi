package Piastrellistaaaaaaa;

public abstract class Pavimento {
    protected abstract String inizia(int t) throws InterruptedException;

    protected abstract void finisci(int t, String b) throws InterruptedException;

    protected final int N = 8;
    protected final int M = 4;

    protected void test(int tipoA, int tipoB) {
        for (int i = 0; i < tipoA; i++) {
            Piastrellista p = new Piastrellista(this, 0);
            p.start();
        }
        for (int i = 0; i < tipoB; i++) {
            Piastrellista p = new Piastrellista(this, 1);
            p.start();
        }
    }
}
