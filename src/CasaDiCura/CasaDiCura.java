package CasaDiCura;

public abstract class CasaDiCura {
    public abstract void chiamaEIniziaOperazione() throws InterruptedException;
    public abstract void fineOperazione() throws InterruptedException;
    public abstract void pazienteEntra() throws InterruptedException;
    public abstract void pazienteEsci() throws InterruptedException;
    protected final int maxPazientiInSala = 3;
    protected int pazientiAttualiInSala = 0;
    protected int personeOperate = 0;

    public void test(int numPazienti) throws InterruptedException{
        Paziente [] p = new Paziente[numPazienti];
        for (int i = 0; i < numPazienti; i++) {
            p[i] = new Paziente(this);
            p[i].start();
        }
        Medico m = new Medico(this);
        m.setDaemon(true);
        m.start();
        for (int i = 0; i < numPazienti; i++) {
            p[i].join();
        }
        System.out.println("Il medico ha finito le visite");
    }
}
