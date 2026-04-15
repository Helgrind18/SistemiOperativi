package Museooo;

public abstract class Museo {
    protected abstract void visitaSA() throws InterruptedException;
    protected abstract void terminaVisitaSA() throws InterruptedException;
    protected abstract void visitaSD() throws InterruptedException;
    protected abstract void terminaVisitaSD() throws InterruptedException;
private int numVisitatori = 40;
    protected void test(){
        for (int i = 0; i < numVisitatori; i++) {
            Visitatore v = new Visitatore(this);
            v.start();

        }

    }
}
