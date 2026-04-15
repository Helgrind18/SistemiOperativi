package Museoooo;

public abstract class Museo {
    protected abstract void visitaSA() throws InterruptedException;
    protected abstract void terminaVisitaSA() throws InterruptedException;
    protected abstract void visitaSD() throws InterruptedException;
    protected abstract void terminaVisitaSD() throws InterruptedException;

    protected final int maxSA = 40;
    protected final int maxSD = 5;

    protected void test(int numVisitatori){
        for (int i = 0; i < numVisitatori; i++) {
            Visitatore v = new Visitatore(this);
            v.start();
        }
    }
}
