package Ferrovia;

public abstract class Ferrovia {
    protected abstract void lavora(int t) throws InterruptedException;
    protected abstract void termina(int t) throws InterruptedException;

    protected final int M = 3;
    protected int operaiTraverse = 4;
    protected int operaiRotaie = 4;

    protected void test(int traverse, int rotaie){
        for (int i = 0; i < traverse; i++) {
            Operaio o = new Operaio(this,0);
            o.start();
        }
        for (int i = 0; i < rotaie; i++) {
            Operaio o = new Operaio(this,1);
            o.start();
        }
    }
}
