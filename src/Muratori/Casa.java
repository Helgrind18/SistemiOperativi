package Muratori;

public abstract class Casa {
    protected abstract boolean inizia(int t) throws InterruptedException;
    protected abstract void termina(int t) throws InterruptedException;
    protected final int N = 5;
    protected final int muratoriMattoni = 5;
    protected final int muratoriCemenento = 7;
    protected void test(int muratoriMattoni, int muratoriCemento){
        for (int i = 0; i < muratoriCemento; i++) {
            Muratore m = new Muratore(this,0); // 0 = muratore cemento
            m.start();
        }
        for (int i = 0; i < muratoriMattoni; i++) {
            Muratore m = new Muratore(this,1); // 1 = muratore mattone
            m.start();
        }
    }
}
