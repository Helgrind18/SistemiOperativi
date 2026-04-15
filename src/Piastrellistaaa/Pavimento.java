package Piastrellistaaa;

public abstract class Pavimento {
    protected abstract String inizia(int t) throws InterruptedException;
    protected abstract void finisci(int t, String B) throws InterruptedException;

    protected final int righe = 8;
    protected final int colonne = 4;

    protected void test(int numA, int numB) throws InterruptedException{
        for (int i = 0; i < numA; i++) {
            Piastrellista p = new Piastrellista(this,0);
            p.start();
        }
        for (int i = 0; i < numB; i++) {
            Piastrellista p = new Piastrellista(this,1);
        }
    }
}
