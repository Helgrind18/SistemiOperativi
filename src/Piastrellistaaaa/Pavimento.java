package Piastrellistaaaa;

public abstract class Pavimento {
    protected abstract String inizia(int t) throws InterruptedException;

    protected abstract void finisci2(int t, String b) throws InterruptedException;

    protected final int N = 8;
    protected final int M = 4;

    protected void test() throws InterruptedException{
        for (int i = 0; i < N; i++) {
            Piastrellista p = new Piastrellista(this,0); // 0 = A
            p.start();
        }
        for (int i = 0; i < N; i++) {
            Piastrellista p = new Piastrellista(this,1); // 1 = B
            p.start();
        }
    }
}
