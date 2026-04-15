package Piastrellistaa;

public abstract class Pavimento {
    public abstract String inizia(int t) throws InterruptedException;
    public abstract void finisci(int t, String b) throws InterruptedException;
    protected final int righe = 8;
    protected final int colonne = 4;

    protected boolean [][] colla = new boolean[righe][colonne];
    protected boolean [][] mattonelle = new boolean[righe][colonne];

    public void test(int tipoA, int tipoB) throws InterruptedException{
        for (int i = 0; i < tipoA; i++) {
            Piastrellista p = new Piastrellista(this,0,0);
            p.start();
        }
        for (int i = 0; i < tipoB; i++) {
            Piastrellista p = new Piastrellista(this,1,0);
            p.start();
        }
    }
}