package Casa;

public abstract class Casa {
    protected abstract boolean inizia(int t) throws InterruptedException;
    protected abstract void termina(int t) throws InterruptedException;

    protected final int muratoriMattoni = 5;
    protected final int muratoriCemento = 7;
    protected final int N = 20;

    protected void test(int n, int muratoriMattoni, int muratoriCemento) throws InterruptedException{
        for (int i = 0; i < muratoriMattoni; i++) {
            Muratore m = new Muratore(this,0);
            m.start();
        }
        for (int i = 0; i < muratoriCemento; i++) {
            Muratore m = new Muratore(this,1);
            m.start();
        }
    }
}
