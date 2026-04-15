package Pistaa;

public abstract class Pista {
    public abstract void noleggia() throws InterruptedException;

    public abstract int entraInPista() throws InterruptedException;

    public abstract void lasciaPista() throws InterruptedException;

    public abstract void riconsegna() throws InterruptedException;

    protected final int pilotiMax = 6;
    protected int [] goKart = {4,8}; // 0 = minorenni, 1 = maggiorenni
    public void test(int pilotiMinorenni, int pilotiMaggiorenni) throws InterruptedException{
        for (int i = 0; i < pilotiMinorenni; i++) {
            Pilota p = new Pilota(this,0);
            p.start();
        }
        for (int i = 0; i < pilotiMaggiorenni; i++) {
            Pilota p = new Pilota(this,1);
            p.start();
        }
    }


}
