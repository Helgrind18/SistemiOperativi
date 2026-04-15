package GalleriaDegliUffizi;

public class Visitatore extends Thread{
    private Galleria g;
    private int lingua;
    public Visitatore(Galleria galleria, int lingua) {
        g = galleria;
        this.lingua = lingua;
    }

    @Override
    public void run() {
        try {
            g.iniziaVisita(lingua);
            g.esci(lingua);
        }catch (InterruptedException e){}
    }
}
