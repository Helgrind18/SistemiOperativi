package Squadra;

public abstract class Palazzo {
    protected abstract void start(int t) throws InterruptedException;
    protected abstract void end(int t) throws InterruptedException;

    protected final int numPiani = 50;
    protected int [] tipo = new int[3];
    protected int pianoAttuale = 0;
    protected void test() throws InterruptedException{
        for (int i = 0; i < tipo.length; i++) {
            tipo[i] = i;
            Squadra s = new Squadra(this,i,0);
            s.start();
        }
    }

}
