package Museo;

public abstract class Museo {
    public abstract void visitaSA()throws InterruptedException;
    public abstract void terminaVisitaSA()throws InterruptedException;
    public abstract void visitaSD() throws InterruptedException;
    public abstract void terminaSD()throws InterruptedException;

    public void test()throws InterruptedException{
        while(true){
            Visitatore v = new Visitatore(this);
            v.start();
        }
    }
}
