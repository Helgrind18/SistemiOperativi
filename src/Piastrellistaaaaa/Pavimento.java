package Piastrellistaaaaa;

public abstract class Pavimento {

    protected abstract String inizia(int t) throws InterruptedException;

    protected abstract void finisci(int t, String b) throws InterruptedException;

    protected final int Nrighe = 8;
    protected final int Mcolonne = 4;

    protected void test(int numA, int numB){
        for (int i = 0; i < numA; i++) {
            Piastrellista p = new Piastrellista(this,0); // 0  = tipo A
            p.start();
        }
        for (int i = 0; i < numB; i++) {
            Piastrellista p = new Piastrellista(this,1); // 0  = tipo B
            p.start();
        }
    }
}
