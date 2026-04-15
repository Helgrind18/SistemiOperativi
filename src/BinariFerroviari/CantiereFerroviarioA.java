package BinariFerroviari;

public abstract class CantiereFerroviarioA {
    public abstract void lavora(int t) throws InterruptedException;
    public abstract void termina(int t) throws InterruptedException;
    protected final int numBinari = 3;
    protected int traverse ;
    protected int rotaie ;

    public void test(int numOperariTraverse, int numOperaiRotaie) throws InterruptedException{
        traverse = numOperariTraverse;
        rotaie = numOperaiRotaie;
        for (int i = 0; i < traverse; i++) {
            Operaio o = new Operaio(this,0);
            o.start();
        }
        for (int i = 0; i < numOperaiRotaie; i++) {
            Operaio o = new Operaio(this,1);
            o.start();
        }
    }
}
