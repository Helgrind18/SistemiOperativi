package CasaDiCuraa;

public abstract class CasaDiCura {
    protected abstract void chiamaEiniziaOperazione() throws InterruptedException;
    protected abstract void fineOperazione() throws InterruptedException;
    protected abstract void pazienteEntra() throws InterruptedException;
    protected abstract void pazienteEsci() throws InterruptedException;
    protected final int numPazienti = 50;
    protected void test() throws InterruptedException{
        Medico m = new Medico(this);
        m.setDaemon(true);
        m.start();
        for (int i = 0; i < numPazienti; i++) {
            Paziente p = new Paziente(this);
            p.start();
        }
    }
}
