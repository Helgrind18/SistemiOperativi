package TreAule;

public abstract class TreAule {
    protected abstract void studenteInizia() throws InterruptedException;
    protected abstract void studenteFinisce() throws InterruptedException;
    protected abstract void docenteChiama () throws InterruptedException;

    protected final int aule = 3;
    protected int [] capienza = {80,60,40};
    protected int index = 0;
    protected void test(int numStudenti){
        Docente d = new Docente(this);
        d.setDaemon(true);
        d.start();
        for (int i = 0; i < numStudenti; i++) {
            Studente s = new Studente(this);
            s.start();
        }
    }

}
