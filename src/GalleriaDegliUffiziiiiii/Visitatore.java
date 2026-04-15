package GalleriaDegliUffiziiiiii;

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
            g.iniziaVisita(lingua); // al massimo si accoda alla sua coda
            g.esci(lingua); // termina la visita e poi esce
        }catch (InterruptedException e){}
    }
}
