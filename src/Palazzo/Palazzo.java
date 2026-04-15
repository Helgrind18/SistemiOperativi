package Palazzo;

public abstract class Palazzo {
    protected abstract void start(int t) throws InterruptedException;
    protected abstract void end(int t) throws InterruptedException;
    protected final int numPiani = 50;
    protected int pianoAttuale = 0;
    protected final int numSquadre = 3;
    protected void test(int numSquadre){
        for (int i = 0; i < numSquadre; i++) {
            Squadra s = new Squadra(this,i);
            s.start();
        }
    }
}
