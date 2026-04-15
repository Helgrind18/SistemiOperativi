package Treninoo;

public class Turista extends Thread {
    private Trenino t;

    public Turista(Trenino trenino) {
        t = trenino;
    }

    @Override
    public void run() {
        try {
            t.turSali();
            t.turScendi();
        } catch (InterruptedException e) {
        }
    }
}
