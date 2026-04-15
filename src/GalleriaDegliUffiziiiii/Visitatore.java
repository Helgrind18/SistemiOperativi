package GalleriaDegliUffiziiiii;

public class Visitatore extends Thread{
    private GalleriaDegliUffizi g;
    private final int lingua;

    public Visitatore(GalleriaDegliUffizi g, int lingua){
        this.g = g;
        this.lingua = lingua;
    }
    public void run(){
        try{
            g.iniziaVisita(lingua);
            g.esci(lingua);
        }catch (InterruptedException e){}
    }
}
