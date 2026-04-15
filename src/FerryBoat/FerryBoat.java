package FerryBoat;

public abstract class FerryBoat {
    public abstract void sali() throws InterruptedException;
    public abstract void parcheggiatiEScendi() throws InterruptedException;
    public abstract void imbarca() throws InterruptedException;
    public abstract void terminaTraghettata() throws InterruptedException;
    private Autovettura [] auto;
    protected final int capienzaMassima = 15;
    protected int personeAttuali = 0;
    public void test(int numAutovetture) throws InterruptedException{
        auto = new Autovettura[numAutovetture];

        for (int i = 0; i < numAutovetture; i++) {
            auto[i] = new Autovettura(this);
            auto[i].start();
        }
        Addetto a = new Addetto(this);
        // a.setDaemon(true);
        a.start();
        /*for (int i = 0; i < numAutovetture; i++) {
            auto[i].join();
        }
        a.join();*/
       // System.out.println("Ho finito");
    }
}
